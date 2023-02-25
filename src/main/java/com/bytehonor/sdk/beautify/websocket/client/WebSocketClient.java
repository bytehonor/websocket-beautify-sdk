package com.bytehonor.sdk.beautify.websocket.client;

import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.beautify.websocket.channel.WssChannelGenerator;
import com.bytehonor.sdk.beautify.websocket.exception.WebSocketBeautifyException;
import com.bytehonor.sdk.beautify.websocket.handler.DefaultWssHandler;
import com.bytehonor.sdk.beautify.websocket.handler.WssHandler;
import com.bytehonor.sdk.beautify.websocket.model.WssMessage;
import com.bytehonor.sdk.beautify.websocket.util.WssUtils;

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
public final class WebSocketClient {

    private static final Logger LOG = LoggerFactory.getLogger(WebSocketClient.class);

    private static final int NORMAL_CLOSURE_STATUS = 1000;

    private final String channel;
    private final String url;
    private final WssHandler handler;
    private WebSocket socket = null;
    private boolean connected = false;

    private final Object lock;

    public WebSocketClient(String url) {
        this(url, new DefaultWssHandler());
    }

    public WebSocketClient(String url, WssHandler handler) {
        Objects.requireNonNull(url, "url");
        Objects.requireNonNull(handler, "handler");

        this.channel = WssChannelGenerator.id();
        this.url = url;
        this.handler = handler;
        this.lock = new Object();
        WebSocketClientHolder.put(this.channel, this);
    }

    /**
     * 与服务器建立连接，参数为服务器的URL connect server
     *
     */
    public void connect() {
        if (connected) {
            LOG.warn("connect already, channel:{}, url:{}", channel, url);
            return;
        }

        LOG.info("connect begin, channel:{}, url:{}", channel, url);

        synchronized (lock) {
            doConnect();
        }
    }

    private void doConnect() {
        close();

        Request request = new Request.Builder().url(url).build();
        OkHttpClient client = OkHttpClientBuilder.build();
        socket = client.newWebSocket(request, new WebSocketListener() {
            @Override
            public void onOpen(WebSocket webSocket, Response response) {
                LOG.info("onOpen, channel:{}, message:{}", channel, response.message());
                connected = true;
                handler.onOpen(channel);
            }

            @Override
            public void onMessage(WebSocket webSocket, String text) {
                if (LOG.isDebugEnabled()) {
                    LOG.debug("onMessage msg:{}", text);
                }
                handler.onMessage(WssMessage.of(channel, text));
            }

            @Override
            public void onClosing(WebSocket webSocket, int code, String reason) {
                LOG.info("onClosing, channel:{}, code:{}, reason:{}", channel, code, reason);
                connected = false;
                webSocket.close(NORMAL_CLOSURE_STATUS, "Long time not to send and receive messages! ");
            }

            @Override
            public void onClosed(WebSocket webSocket, int code, String reason) {
                LOG.info("onClosed, channel:{}, code:{}, reason:{}", channel, code, reason);
                connected = false;
                handler.onClosed(channel);
            }

            @Override
            public void onFailure(WebSocket webSocket, Throwable t, Response response) {
                LOG.error("onFailure, channel:{}, error:{}", channel, t.getMessage());
                connected = false;
                handler.onFailure(channel, t);
            }

            @Override
            public void onMessage(WebSocket webSocket, ByteString bytes) {
                String src = WssUtils.uncompress(bytes.toByteArray());
                LOG.info("onMessage bytes:{}", src);
            }
        });
    }

    public void send(String text) {
        if (connected) {
            LOG.info("send channel:{}, text:{}", channel, text);
            socket.send(text);
            return;
        }
        LOG.error("send failed, channel:{} disconnected, text:{}", channel, text);
        connected = false;
        throw new WebSocketBeautifyException("send failed, disconnected channel:" + channel);
    }

    /**
     * 断开连接 Close Connection
     */
    public void close() {
        if (connected == false) {
            return;
        }
        LOG.info("close channel:{}", channel);
        connected = false;
        if (null != socket) {
            try {
                socket.close(NORMAL_CLOSURE_STATUS, "User close connect !!!");
            } catch (Exception e) {
                LOG.error("close channel:{} error", channel, e);
            }
        }
    }

    public String channel() {
        return channel;
    }

    public boolean connected() {
        return connected;
    }

}
