package com.bytehonor.sdk.beautify.websocket.client;

import java.util.List;
import java.util.Objects;

import com.bytehonor.sdk.beautify.websocket.common.core.WebSocketConsumer;
import com.bytehonor.sdk.beautify.websocket.common.core.WebSocketMessageDispatcher;

/**
 * 将 {@link WebSocketClientListener} 与显式注册的消费者适配为 {@link WebSocketClientHandler}。
 *
 * @author lijianqiang
 *
 */
final class WebSocketClientListenerAdapter implements WebSocketClientHandler {

    private final WebSocketClientListener listener;

    private final WebSocketMessageDispatcher dispatcher;

    WebSocketClientListenerAdapter(WebSocketClientListener listener, List<WebSocketConsumer> consumers) {
        this.listener = Objects.requireNonNull(listener, "listener");
        this.dispatcher = WebSocketMessageDispatcher.of(consumers);
    }

    @Override
    public void onOpen(String stamp) {
        listener.onOpen(stamp);
    }

    @Override
    public void onClosed(String stamp, int code, String reason) {
        listener.onClosed(stamp, code, reason);
    }

    @Override
    public void onError(String stamp, Throwable error) {
        listener.onError(stamp, error);
    }

    @Override
    public void onMessage(String stamp, String text) {
        dispatcher.onMessage(stamp, text);
    }

    @Override
    public void onBinary(String stamp, byte[] bytes) {
        dispatcher.onBinary(stamp, bytes);
    }
}
