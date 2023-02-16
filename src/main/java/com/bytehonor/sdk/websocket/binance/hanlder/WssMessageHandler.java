package com.bytehonor.sdk.websocket.binance.hanlder;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WssMessageHandler {

    private static final Logger LOG = LoggerFactory.getLogger(WssMessageHandler.class);

    public static void handle(String text) {
        try {
            doHandle(text);
        } catch (Exception e) {
            LOG.error("doHandle text:({}) error", text, e);
        }
    }

    public static void doHandle(String text) {
        LOG.info("text:{}", text);
    }

}
