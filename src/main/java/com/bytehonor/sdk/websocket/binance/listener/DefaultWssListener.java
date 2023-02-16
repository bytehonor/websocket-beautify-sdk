package com.bytehonor.sdk.websocket.binance.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DefaultWssListener implements WssListener {

    private static final Logger LOG = LoggerFactory.getLogger(DefaultWssListener.class);

    @Override
    public void onOpen() {
        LOG.info("WSS client onOpen");
    }

    @Override
    public void onClosed() {
        LOG.warn("WSS client onClosed");
    }

    @Override
    public void onError(Throwable t) {
        LOG.error("WSS client onError", t);
    }

}
