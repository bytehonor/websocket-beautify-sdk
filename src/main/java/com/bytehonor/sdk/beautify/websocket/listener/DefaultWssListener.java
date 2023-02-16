package com.bytehonor.sdk.beautify.websocket.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DefaultWssListener implements WssListener {

    private static final Logger LOG = LoggerFactory.getLogger(DefaultWssListener.class);

    @Override
    public void onOpen() {
        LOG.info("WSS onOpen");
    }

    @Override
    public void onClosed() {
        LOG.warn("WSS onClosed");
    }

    @Override
    public void onFailure(Throwable t) {
        LOG.error("WSS onError", t);
    }

    @Override
    public void onMessage(String text) {
        LOG.info("WSS onMessage, text:{}", text);

    }

}
