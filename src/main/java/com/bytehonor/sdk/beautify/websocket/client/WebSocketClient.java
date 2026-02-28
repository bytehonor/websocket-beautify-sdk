package com.bytehonor.sdk.beautify.websocket.client;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.beautify.websocket.exception.WebSocketBeautifyException;
import com.bytehonor.sdk.beautify.websocket.handler.DefaultWebSocketHandler;
import com.bytehonor.sdk.beautify.websocket.handler.WebSocketHandler;
import com.bytehonor.sdk.beautify.websocket.model.WssMessage;
import com.bytehonor.sdk.beautify.websocket.stamp.WssStampGenerator;
import com.bytehonor.sdk.beautify.websocket.util.WssCompressKit;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;

/**
 * @author lijianqiang
 *
 */
public final class WebSocketClient implements Serializable {

    private static final long serialVersionUID = 277615403374585374L;

    private static final Logger LOG = LoggerFactory.getLogger(WebSocketClient.class);

    private static final int NORMAL_CLOSURE_STATUS = 1000;

    private final String stamp;
    private final String url;
    private final WebSocketHandler handler;
    
    private WebSocket socket = null;
    private boolean connected = false;

    private final Object lock;
    private final Map<String, String> headers;

    private WebSocketClient(String url, WebSocketHandler handler) {
        Objects.requireNonNull(url, "url");

        this.stamp = WssStampGenerator.id();
        this.url = url;
        this.handler = handler;
        this.lock = new Object();
        this.headers = new HashMap<String, String>();
        WebSocketHolder.put(this.stamp, this);
    }

    /**
     * 与服务器建立连接，参数为服务器的URL connect server
     *
     */
    public void connect() {
        if (connected) {
            LOG.warn("connect already, stamp:{}, url:{}", stamp, url);
            return;
        }

        LOG.info("connect begin, stamp:{}, url:{}", stamp, url);

        synchronized (lock) {
            doConnect();
        }
    }

    private void doConnect() {
        close();

        // new Request.Builder().url(url).build();
        Request request = OkHttpClientBuilder.request(url, headers);
        OkHttpClient client = OkHttpClientBuilder.client();
        socket = client.newWebSocket(request, new WebSocketListener() {
            @Override
            public void onOpen(WebSocket webSocket, Response response) {
                handleOpen(response.message());
            }

            @Override
            public void onMessage(WebSocket webSocket, String text) {
                handleMessage(text);
            }

            @Override
            public void onClosing(WebSocket webSocket, int code, String reason) {
                webSocket.close(NORMAL_CLOSURE_STATUS, "Long time not to send and receive messages! ");
                handleClosing(code, reason);
            }

            @Override
            public void onClosed(WebSocket webSocket, int code, String reason) {
                handleClosed(code, reason);
            }

            @Override
            public void onFailure(WebSocket webSocket, Throwable t, Response response) {
                handleFailure(t);
            }

            @Override
            public void onMessage(WebSocket webSocket, ByteString bytes) {
                String src = WssCompressKit.uncompress(bytes.toByteArray());
                LOG.warn("onMessage bytes:{}", src);
            }
        });
    }

    private void handleOpen(String message) {
        LOG.debug("handleOpen, stamp:{}, message:{}", stamp, message);
        connected = true;
        if (handler == null) {
            return;
        }
        handler.onOpen(stamp);
    }

    private void handleMessage(String text) {
        // LOG.debug("handleMessage stamp:{}, msg:{}", stamp, text);
        if (handler == null) {
            return;
        }
        handler.onMessage(WssMessage.of(stamp, text));
    }

    private void handleClosed(int code, String reason) {
        LOG.warn("handleClosed, stamp:{}, code:{}, reason:{}", stamp, code, reason);
        connected = false;
        if (handler == null) {
            return;
        }
        handler.onClosed(stamp);
    }

    private void handleClosing(int code, String reason) {
        LOG.warn("handleClosing, stamp:{}, code:{}, reason:{}", stamp, code, reason);
        connected = false;
    }

    private void handleFailure(Throwable t) {
        LOG.error("handleFailure, stamp:{}, error:{}", stamp, t.getMessage());
        connected = false;
        if (handler == null) {
            return;
        }
        handler.onFailure(stamp, t);
    }

    private void addHeader(String key, String value) {
        Objects.requireNonNull(key, "key");

        if (value == null || value.isEmpty()) {
            return;
        }
        this.headers.put(key, value);
    }

    public void send(String text) {
        if (connected) {
            LOG.info("send stamp:{}, text:{}", stamp, text);
            socket.send(text);
            return;
        }
        LOG.error("send failed, stamp:{} disconnected, text:{}", stamp, text);
        connected = false;
        throw new WebSocketBeautifyException("send failed, disconnected stamp:" + stamp);
    }

    /**
     * 断开连接 Close Connection
     */
    public void close() {
        if (connected == false) {
            return;
        }
        LOG.info("close stamp:{}", stamp);
        connected = false;
        if (null != socket) {
            try {
                socket.close(NORMAL_CLOSURE_STATUS, "User close connect !!!");
            } catch (Exception e) {
                LOG.error("close stamp:{} error", stamp, e);
            }
        }
    }

    public String stamp() {
        return stamp;
    }

    public boolean connected() {
        return connected;
    }

    public static Builder builder(String url, WebSocketHandler handler) {
        return new Builder(url, handler);
    }
    
    public static Builder builder(String url) {
        return new Builder(url, new DefaultWebSocketHandler());
    }

    public static final class Builder {

        private final WebSocketClient client;

        private Builder(String url, WebSocketHandler handler) {
            this.client = new WebSocketClient(url, handler);
        }

        public Builder header(String key, String value) {
            this.client.addHeader(key, value);
            return this;
        }

        public WebSocketClient build() {
            return client;
        }

    }
}
