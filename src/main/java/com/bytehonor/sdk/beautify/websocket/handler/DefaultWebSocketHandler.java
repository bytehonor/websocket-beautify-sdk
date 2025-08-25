package com.bytehonor.sdk.beautify.websocket.handler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.beautify.websocket.model.WssMessage;

/**
 * @author lijianqiang
 *
 */
public class DefaultWebSocketHandler implements WebSocketHandler {

    private static final Logger LOG = LoggerFactory.getLogger(DefaultWebSocketHandler.class);

    @Override
    public void onOpen(String stamp) {
        LOG.info("WSS onOpen stamp:{}", stamp);
    }

    @Override
    public void onMessage(WssMessage message) {
        LOG.info("WSS onMessage, stamp:{}, text:{}", message.getStamp(), message.getText());
    }

    @Override
    public void onClosed(String stamp) {
        LOG.warn("WSS onClosed, stamp:{}", stamp);
    }

    @Override
    public void onFailure(String stamp, Throwable t) {
        LOG.error("WSS onFailure stamp:{}, error", stamp, t);
    }

}
