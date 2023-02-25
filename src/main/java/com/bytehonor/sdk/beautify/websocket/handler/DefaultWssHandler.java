package com.bytehonor.sdk.beautify.websocket.handler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.beautify.websocket.model.WssMessage;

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
    public void onMessage(WssMessage message) {
        LOG.info("WSS onMessage, channel:{}, text:{}", message.getChannel(), message.getText());
    }

    @Override
    public void onClosed(String channel) {
        LOG.warn("WSS onClosed, channel:{}", channel);
    }

    @Override
    public void onFailure(String channel, Throwable t) {
        LOG.error("WSS onFailure channel:{}, error", channel, t);
    }

    

}
