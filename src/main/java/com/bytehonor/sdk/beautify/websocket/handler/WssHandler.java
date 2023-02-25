package com.bytehonor.sdk.beautify.websocket.handler;

import com.bytehonor.sdk.beautify.websocket.model.WssMessage;

/**
 * @author lijianqiang
 *
 */
public interface WssHandler {

    public void onOpen(String channel);

    public void onMessage(WssMessage message);

    public void onClosed(String channel);

    public void onFailure(String channel, Throwable t);

}
