package com.bytehonor.sdk.beautify.websocket.handler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author lijianqiang
 *
 */
public class DefaultWssHandler implements WssHandler {

    private static final Logger LOG = LoggerFactory.getLogger(DefaultWssHandler.class);

    @Override
    public void onOpen(String channel) {
        LOG.info("WSS onOpen channel:{}", channel);
    }

    @Override
    public void onMessage(String channel, String text) {
        LOG.info("WSS onMessage, channel:{}, text:{}", channel, text);
    }

    @Override
    public void onClosed(String channel) {
        LOG.warn("WSS onClosed, channel:{}", channel);
    }

    @Override
    public void onFailure(String channel, Throwable t) {
        LOG.error("WSS onError channel:{}, error", channel, t);
    }

}
