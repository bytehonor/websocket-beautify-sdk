package com.bytehonor.sdk.websocket.binance.task;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.lang.spring.thread.SafeTask;
import com.bytehonor.sdk.websocket.binance.client.OkxWebSocketContanier;

public class OkxClientPingTask extends SafeTask {

    private static final Logger LOG = LoggerFactory.getLogger(OkxClientPingTask.class);

    @Override
    public void runInSafe() {
        try {
            OkxWebSocketContanier.ping();
        } catch (Exception e) {
            LOG.error("ping error:{}", e.getMessage());
            OkxWebSocketContanier.reconnect();
        }
    }

}
