package com.bytehonor.sdk.beautify.websocket.handler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import okhttp3.WebSocket;

public class DefaultWssHandler implements WssHandler {

    private static final Logger LOG = LoggerFactory.getLogger(DefaultWssHandler.class);

    @Override
    public void onOpen(WebSocket webSocket) {
        LOG.info("WSS onOpen");
    }

    @Override
    public void onMessage(WebSocket webSocket, String text) {
        LOG.info("WSS onMessage, text:{}", text);

    }

    @Override
    public void onClosed() {
        LOG.warn("WSS onClosed");
    }

    @Override
    public void onFailure(Throwable t) {
        LOG.error("WSS onError", t);
    }

}
