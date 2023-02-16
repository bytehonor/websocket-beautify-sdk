package com.bytehonor.sdk.beautify.websocket.client;

import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.beautify.websocket.exception.WebSocketBeautifyException;
import com.bytehonor.sdk.beautify.websocket.handler.DefaultWssHandler;
import com.bytehonor.sdk.beautify.websocket.handler.WssHandler;
import com.bytehonor.sdk.beautify.websocket.util.WssUtils;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;

/**
 * https://blog.csdn.net/weixin_37460672/article/details/103236369
 * 
 * https://github.com/a1093826765/virtual
 * 
 * @author lijianqiang
 *
 */
public class WebSocketClient {

    private static final Logger LOG = LoggerFactory.getLogger(WebSocketClient.class);

    private static final int NORMAL_CLOSURE_STATUS = 1000;

    private final String url;
    private final WssHandler handler;
    private final OkHttpClient client;
    private WebSocket socket = null;
    private boolean connected = false;

    private final Object lock;

//    private boolean ping = false;

//    private final ScheduledExecutorService service = Executors.newSingleThreadScheduledExecutor();

    public WebSocketClient(String url) {
        this(url, new DefaultWssHandler());
    }

    public WebSocketClient(String url, WssHandler handler) {
        Objects.requireNonNull(url, "url");
        Objects.requireNonNull(handler, "handler");
        this.url = url;
        this.handler = handler;
        this.client = OkHttpClientBuilder.build();
        this.lock = new Object();
    }

    /**
     * 与服务器建立连接，参数为服务器的URL connect server
     *
     * @param url
     */
    public void connect() {
        if (connected) {
            LOG.warn("connect already, url:{}", url);
            return;
        }
        LOG.info("connect begin, url:{}", url);

        synchronized (lock) {
            doConnect();
        }
    }

    private void doConnect() {
        close();

        Request request = new Request.Builder().url(url).build();
        socket = client.newWebSocket(request, new WebSocketListener() {
            @Override
            public void onOpen(WebSocket webSocket, Response response) {
                if (LOG.isDebugEnabled()) {
                    LOG.debug("onOpen, message:{}", response.message());
                }
                connected = true;
                handler.onOpen(webSocket);
            }

            @Override
            public void onMessage(WebSocket webSocket, String text) {
                if (LOG.isDebugEnabled()) {
                    LOG.debug("onMessage msg:{}", text);
                }
                handler.onMessage(webSocket, text);
            }

            @Override
            public void onClosing(WebSocket webSocket, int code, String reason) {
                LOG.info("onClosing, code:{}, reason:{}", code, reason);
                connected = false;
                webSocket.close(1000, "Long time not to send and receive messages! ");
            }

            @Override
            public void onClosed(WebSocket webSocket, int code, String reason) {
                LOG.info("onClosed, code:{}, reason:{}", code, reason);
                connected = false;
                handler.onClosed();
            }

            @Override
            public void onFailure(WebSocket webSocket, Throwable t, Response response) {
                LOG.error("onFailure, error:{}", t.getMessage());
                connected = false;
                handler.onFailure(t);
            }

            @Override
            public void onMessage(WebSocket webSocket, ByteString bytes) {
                String src = WssUtils.uncompress(bytes.toByteArray());
                LOG.info("onMessage bytes:{}", src);
            }
        });
    }

    public void send(String text) {
        if (null != socket && connected) {
            LOG.info("sendMessage text:{}", text);
            socket.send(text);
            return;
        }
        LOG.error("send no connection!");
        connected = false;
        throw new WebSocketBeautifyException("sendMessage no connection!");
    }

    /**
     * 断开连接 Close Connection
     */
    public void close() {
        if (connected == false) {
            return;
        }
        LOG.info("closeConnection!");
        connected = false;
        if (null != socket) {
            try {
                socket.close(NORMAL_CLOSURE_STATUS, "User close connect !!!");
            } catch (Exception e) {
                LOG.error("closeConnection error", e);
            }
        }
    }

    public boolean isConnected() {
        return connected;
    }

}
