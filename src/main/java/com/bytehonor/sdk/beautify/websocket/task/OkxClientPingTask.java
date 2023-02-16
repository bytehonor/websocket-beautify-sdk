package com.bytehonor.sdk.beautify.websocket.task;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.beautify.websocket.client.OkxWebSocketContanier;
import com.bytehonor.sdk.lang.spring.thread.SafeTask;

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
