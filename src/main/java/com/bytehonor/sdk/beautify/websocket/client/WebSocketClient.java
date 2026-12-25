package com.bytehonor.sdk.beautify.websocket.client;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.beautify.websocket.common.cache.WebSocketHolder;
import com.bytehonor.sdk.beautify.websocket.common.core.WebSocketConsumer;
import com.bytehonor.sdk.beautify.websocket.common.exception.WebSocketBeautifyException;
import com.bytehonor.sdk.beautify.websocket.common.model.WebSocketClientConfig;
import com.bytehonor.sdk.beautify.websocket.common.stamp.WssStampGenerator;
import com.bytehonor.sdk.beautify.websocket.common.task.WebSocketTask;
import com.bytehonor.sdk.beautify.websocket.common.task.WebSocketTaskScheduler;

import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;

/**
 * WebSocket 客户端入口。
 * <p>
 * 负责连接状态机、心跳保活、断线自动重连与优雅关闭；生命周期回调由
 * {@link WebSocketClientListener} 处理，业务消息通过 Builder 显式注册
 * {@link WebSocketConsumer} 处理。
 * </p>
 *
 * @author lijianqiang
 *
 */
public final class WebSocketClient implements AutoCloseable {

    private static final Logger LOG = LoggerFactory.getLogger(WebSocketClient.class);

    private static final int NORMAL_CLOSURE_STATUS = 1000;

    private enum State {
        NEW, CONNECTING, OPEN, CLOSING, CLOSED
    }

    private final String stamp;
    private final String url;
    private final Supplier<String> urlSupplier;
    private final WebSocketClientConfig config;
    private final WebSocketClientHandler handler;
    private final Map<String, String> headers;

    private final Object connectLock = new Object();
    private final AtomicReference<State> state = new AtomicReference<State>(State.NEW);
    private final AtomicBoolean running = new AtomicBoolean(false);
    private final AtomicBoolean closed = new AtomicBoolean(false);

    private volatile WebSocket socket;
    private volatile ScheduledFuture<?> heartbeatFuture;

    private WebSocketClient(Builder builder, WebSocketClientHandler handler) {
        this.stamp = WssStampGenerator.id();
        this.url = builder.url;
        this.urlSupplier = builder.urlSupplier;
        this.config = builder.config;
        this.handler = handler;
        this.headers = Collections.unmodifiableMap(new LinkedHashMap<String, String>(builder.headers));
    }

    /**
     * 启动客户端：建立连接并开启心跳与断线重连检测；重复调用不会创建重复的心跳任务。
     */
    public void run() {
        if (closed.get()) {
            LOG.warn("WebSocket client already closed, stamp:{}", stamp);
            return;
        }
        if (running.compareAndSet(false, true) == false) {
            LOG.warn("WebSocket client already running, stamp:{}", stamp);
            return;
        }
        connect();
        keepAlive();
    }

    /**
     * 发起连接；已连接或正在连接时忽略，重复调用安全。
     */
    public void connect() {
        if (closed.get()) {
            return;
        }
        synchronized (connectLock) {
            if (closed.get()) {
                return;
            }
            State current = state.get();
            if (current == State.OPEN || current == State.CONNECTING) {
                LOG.debug("connect ignored, stamp:{}, state:{}", stamp, current);
                return;
            }
            doConnect();
        }
    }

    /**
     * 发送文本消息；未连接或发送队列拒绝时抛出异常。
     *
     * @param text 文本消息
     */
    public void send(String text) {
        Objects.requireNonNull(text, "text");
        if (text.isEmpty()) {
            throw new IllegalArgumentException("text must not be empty");
        }
        WebSocket target = this.socket;
        if (state.get() != State.OPEN || target == null) {
            throw new WebSocketBeautifyException("send failed, disconnected stamp:" + stamp);
        }
        boolean accepted = false;
        try {
            accepted = target.send(text);
        } catch (Exception e) {
            throw new WebSocketBeautifyException("send failed, stamp:" + stamp + ", error:" + e.getMessage(), e);
        }
        if (accepted == false) {
            LOG.warn("send rejected, stamp:{}, textLength:{}", stamp, text.length());
            throw new WebSocketBeautifyException("send rejected, stamp:" + stamp);
        }
        if (LOG.isDebugEnabled()) {
            LOG.debug("send ok, stamp:{}, textLength:{}", stamp, text.length());
        }
    }

    /**
     * 返回客户端连接标识。
     *
     * @return 连接标识
     */
    public String getStamp() {
        return stamp;
    }

    /**
     * 判断当前连接是否处于可用状态。
     *
     * @return true 表示连接已建立且未关闭
     */
    public boolean isConnected() {
        return state.get() == State.OPEN && socket != null;
    }

    /**
     * 关闭连接、取消心跳任务并移除缓存；重复调用安全。
     */
    @Override
    public void close() {
        if (closed.compareAndSet(false, true) == false) {
            return;
        }
        running.set(false);
        ScheduledFuture<?> future = heartbeatFuture;
        if (future != null) {
            future.cancel(false);
            heartbeatFuture = null;
        }
        WebSocket old = null;
        State previous = null;
        synchronized (connectLock) {
            previous = state.getAndSet(State.CLOSED);
            old = this.socket;
            this.socket = null;
        }
        if (old != null) {
            try {
                if (previous == State.OPEN || previous == State.CLOSING) {
                    old.close(NORMAL_CLOSURE_STATUS, "client close");
                } else {
                    old.cancel();
                }
            } catch (Exception e) {
                LOG.warn("close socket error, stamp:{}", stamp, e);
            }
        }
        WebSocketHolder.remove(stamp, this);
        LOG.info("WebSocket client closed, stamp:{}", stamp);
    }

    private void keepAlive() {
        heartbeatFuture = WebSocketTaskScheduler.schedule(new WebSocketTask() {
            @Override
            public void handle() {
                if (closed.get()) {
                    return;
                }
                try {
                    if (isConnected()) {
                        String text = config.heartbeat();
                        if (text != null && text.isEmpty() == false) {
                            send(text);
                        }
                    } else {
                        connect();
                    }
                } catch (Exception e) {
                    LOG.warn("heartbeat error, try reconnect, stamp:{}, error:{}", stamp, e.getMessage());
                    forceReconnect();
                }
            }
        }, config.getHeartbeatDelayMillis(), config.getHeartbeatIntervalMillis());
    }

    private void forceReconnect() {
        if (closed.get()) {
            return;
        }
        synchronized (connectLock) {
            if (closed.get()) {
                return;
            }
            discardSocket();
            doConnect();
        }
    }

    // 调用方需持有 connectLock
    private void doConnect() {
        discardSocket();
        state.set(State.CONNECTING);
        String targetUrl = null;
        try {
            targetUrl = resolveUrl();
            LOG.info("connect begin, stamp:{}, url:{}", stamp, safeUrl(targetUrl));
            Request request = OkHttpClientHolder.request(targetUrl, headers);
            WebSocket created = OkHttpClientHolder.client().newWebSocket(request, new WebSocketEventsListener());
            this.socket = created;
            WebSocketHolder.put(stamp, this);
        } catch (Exception e) {
            state.set(State.CLOSED);
            LOG.error("connect failed, stamp:{}, url:{}", stamp, safeUrl(targetUrl), e);
            notifyError(e);
        }
    }

    // 调用方需持有 connectLock
    private void discardSocket() {
        WebSocket old = this.socket;
        this.socket = null;
        if (old != null) {
            try {
                old.cancel();
            } catch (Exception e) {
                LOG.warn("cancel old socket error, stamp:{}", stamp, e);
            }
        }
    }

    private String resolveUrl() {
        if (urlSupplier != null) {
            String target = urlSupplier.get();
            if (target == null || target.isEmpty()) {
                throw new WebSocketBeautifyException("url supplier returned empty url");
            }
            return target;
        }
        return url;
    }

    private boolean isCurrent(WebSocket webSocket) {
        synchronized (connectLock) {
            return this.socket == webSocket;
        }
    }

    private void handleOpen(WebSocket webSocket, Response response) {
        synchronized (connectLock) {
            if (this.socket != webSocket) {
                LOG.debug("stale onOpen ignored, stamp:{}", stamp);
                return;
            }
            state.set(State.OPEN);
        }
        LOG.info("onOpen, stamp:{}, code:{}", stamp, response == null ? 0 : response.code());
        try {
            handler.onOpen(stamp);
        } catch (Exception e) {
            LOG.error("handler onOpen error, stamp:{}", stamp, e);
        }
    }

    private void handleMessage(WebSocket webSocket, String text) {
        if (isCurrent(webSocket) == false) {
            return;
        }
        try {
            handler.onMessage(stamp, text);
        } catch (Exception e) {
            LOG.error("handler onMessage error, stamp:{}", stamp, e);
        }
    }

    private void handleBinary(WebSocket webSocket, ByteString bytes) {
        if (isCurrent(webSocket) == false) {
            return;
        }
        try {
            handler.onBinary(stamp, bytes == null ? new byte[0] : bytes.toByteArray());
        } catch (Exception e) {
            LOG.error("handler onBinary error, stamp:{}", stamp, e);
        }
    }

    private void handleClosing(WebSocket webSocket, int code, String reason) {
        synchronized (connectLock) {
            if (this.socket != webSocket) {
                return;
            }
            state.compareAndSet(State.OPEN, State.CLOSING);
        }
        LOG.warn("onClosing, stamp:{}, code:{}, reason:{}", stamp, code, reason);
        try {
            webSocket.close(NORMAL_CLOSURE_STATUS, null);
        } catch (Exception e) {
            LOG.warn("close ack failed, stamp:{}", stamp, e);
        }
    }

    private void handleClosed(WebSocket webSocket, int code, String reason) {
        synchronized (connectLock) {
            if (this.socket != webSocket) {
                return;
            }
            this.socket = null;
            state.set(State.CLOSED);
        }
        LOG.warn("onClosed, stamp:{}, code:{}, reason:{}", stamp, code, reason);
        try {
            handler.onClosed(stamp, code, reason);
        } catch (Exception e) {
            LOG.error("handler onClosed error, stamp:{}", stamp, e);
        }
    }

    private void handleFailure(WebSocket webSocket, Throwable t, Response response) {
        synchronized (connectLock) {
            if (this.socket != webSocket) {
                return;
            }
            this.socket = null;
            state.set(State.CLOSED);
        }
        LOG.error("onFailure, stamp:{}, error:{}", stamp, t == null ? "unknown" : t.getMessage(), t);
        notifyError(t == null ? new WebSocketBeautifyException("websocket failure") : t);
    }

    private void notifyError(Throwable error) {
        try {
            handler.onError(stamp, error);
        } catch (Exception e) {
            LOG.error("handler onError error, stamp:{}", stamp, e);
        }
    }

    private static String safeUrl(String url) {
        if (url == null) {
            return "";
        }
        int index = url.indexOf('?');
        return index < 0 ? url : url.substring(0, index) + "?***";
    }

    private final class WebSocketEventsListener extends WebSocketListener {

        @Override
        public void onOpen(WebSocket webSocket, Response response) {
            handleOpen(webSocket, response);
        }

        @Override
        public void onMessage(WebSocket webSocket, String text) {
            handleMessage(webSocket, text);
        }

        @Override
        public void onMessage(WebSocket webSocket, ByteString bytes) {
            handleBinary(webSocket, bytes);
        }

        @Override
        public void onClosing(WebSocket webSocket, int code, String reason) {
            handleClosing(webSocket, code, reason);
        }

        @Override
        public void onClosed(WebSocket webSocket, int code, String reason) {
            handleClosed(webSocket, code, reason);
        }

        @Override
        public void onFailure(WebSocket webSocket, Throwable t, Response response) {
            handleFailure(webSocket, t, response);
        }
    }

    public static Builder builder(String url) {
        return new Builder(Objects.requireNonNull(url, "url"), null);
    }

    /**
     * 使用动态地址构建客户端，每次建连/重连都会调用一次 {@code urlSupplier}，
     * 适用于地址带时效签名或 listenKey 的场景。
     *
     * @param urlSupplier 地址提供者
     * @return 构建器
     */
    public static Builder builder(Supplier<String> urlSupplier) {
        return new Builder(null, Objects.requireNonNull(urlSupplier, "urlSupplier"));
    }

    /**
     * WebSocketClient 构建器。
     *
     * @author lijianqiang
     */
    public static final class Builder {

        private final String url;
        private final Supplier<String> urlSupplier;
        private final WebSocketClientConfig config;
        private final Map<String, String> headers;
        private final List<WebSocketConsumer> consumers;
        private WebSocketClientListener listener;

        private Builder(String url, Supplier<String> urlSupplier) {
            if (url != null && url.isEmpty()) {
                throw new IllegalArgumentException("url must not be empty");
            }
            this.url = url;
            this.urlSupplier = urlSupplier;
            this.config = new WebSocketClientConfig();
            this.headers = new LinkedHashMap<String, String>();
            this.consumers = new ArrayList<WebSocketConsumer>();
            this.listener = null;
        }

        /**
         * 设置客户端生命周期监听器，业务消息通过 {@link #consumer(WebSocketConsumer)}
         * 或 {@link #consumers(Collection)} 显式注册。
         *
         * @param listener 客户端生命周期监听器
         * @return 当前构建器
         */
        public Builder listener(WebSocketClientListener listener) {
            this.listener = Objects.requireNonNull(listener, "listener");
            return this;
        }

        /**
         * 显式注册一个业务消费者，同一消费者实例重复注册会在构建时报错。
         *
         * @param consumer 消息消费者
         * @return 当前构建器
         */
        public Builder consumer(WebSocketConsumer consumer) {
            this.consumers.add(Objects.requireNonNull(consumer, "consumer"));
            return this;
        }

        /**
         * 批量显式注册业务消费者，保持传入顺序。
         *
         * @param consumers 消费者集合
         * @return 当前构建器
         */
        public Builder consumers(Collection<WebSocketConsumer> consumers) {
            Objects.requireNonNull(consumers, "consumers");
            for (WebSocketConsumer consumer : consumers) {
                Objects.requireNonNull(consumer, "consumer");
            }
            this.consumers.addAll(consumers);
            return this;
        }

        /**
         * 设置握手请求头。
         *
         * @param key   请求头名称
         * @param value 请求头值，为空时忽略
         * @return 当前构建器
         */
        public Builder header(String key, String value) {
            Objects.requireNonNull(key, "key");
            if (value == null || value.isEmpty()) {
                return this;
            }
            this.headers.put(key, value);
            return this;
        }

        /**
         * 批量设置握手请求头。
         *
         * @param headers 请求头集合
         * @return 当前构建器
         */
        public Builder headers(Map<String, String> headers) {
            Objects.requireNonNull(headers, "headers");
            for (Entry<String, String> entry : headers.entrySet()) {
                header(entry.getKey(), entry.getValue());
            }
            return this;
        }

        /**
         * 设置心跳文本与首次延迟、周期间隔。
         *
         * @param text           心跳文本
         * @param delayMillis    首次延迟毫秒数
         * @param intervalMillis 周期间隔毫秒数
         * @return 当前构建器
         */
        public Builder heartbeat(String text, long delayMillis, long intervalMillis) {
            Objects.requireNonNull(text, "heartbeatText");
            if (text.isEmpty()) {
                throw new IllegalArgumentException("heartbeatText must not be empty");
            }
            validateHeartbeat(delayMillis, intervalMillis);
            this.config.setHeartbeatText(text);
            this.config.setHeartbeatDelayMillis(delayMillis);
            this.config.setHeartbeatIntervalMillis(intervalMillis);
            return this;
        }

        /**
         * 设置动态心跳文本与首次延迟、周期间隔；每次心跳都会调用一次 supplier。
         *
         * @param textSupplier   心跳文本提供者
         * @param delayMillis    首次延迟毫秒数
         * @param intervalMillis 周期间隔毫秒数
         * @return 当前构建器
         */
        public Builder heartbeat(Supplier<String> textSupplier, long delayMillis, long intervalMillis) {
            Objects.requireNonNull(textSupplier, "heartbeatTextSupplier");
            validateHeartbeat(delayMillis, intervalMillis);
            this.config.setHeartbeatSupplier(textSupplier);
            this.config.setHeartbeatDelayMillis(delayMillis);
            this.config.setHeartbeatIntervalMillis(intervalMillis);
            return this;
        }

        private static void validateHeartbeat(long delayMillis, long intervalMillis) {
            if (delayMillis < 0 || intervalMillis < 1) {
                throw new IllegalArgumentException(
                        "invalid heartbeat delay:" + delayMillis + ", interval:" + intervalMillis);
            }
        }

        /**
         * 构建客户端实例。
         *
         * @return WebSocket 客户端
         */
        public WebSocketClient build() {
            WebSocketClientListener target = this.listener == null ? new DefaultWebSocketClientListener() : this.listener;
            WebSocketClientHandler resolved = new WebSocketClientListenerAdapter(target, consumers);
            return new WebSocketClient(this, resolved);
        }

        /**
         * 一步构建并启动客户端（等价于 build().run()）。
         *
         * @return 已启动的 WebSocket 客户端
         */
        public WebSocketClient start() {
            WebSocketClient client = build();
            client.run();
            return client;
        }
    }
}
