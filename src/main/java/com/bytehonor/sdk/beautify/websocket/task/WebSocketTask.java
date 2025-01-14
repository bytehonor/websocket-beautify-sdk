package com.bytehonor.sdk.beautify.websocket.task;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author lijianqiang
 *
 */
public abstract class WebSocketTask implements Runnable {

    private static final Logger LOG = LoggerFactory.getLogger(WebSocketTask.class);

    @Override
    public final void run() {
        try {
            process();
        } catch (Exception e) {
            LOG.error("WebSocketTask error", e);
        }
    }

    public abstract void process();
}
