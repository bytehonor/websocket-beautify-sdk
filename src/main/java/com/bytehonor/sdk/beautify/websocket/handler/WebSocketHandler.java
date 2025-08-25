package com.bytehonor.sdk.beautify.websocket.handler;

import com.bytehonor.sdk.beautify.websocket.model.WssMessage;

/**
 * @author lijianqiang
 *
 */
public interface WebSocketHandler {

    public void onOpen(String stamp);

    public void onMessage(WssMessage message);

    public void onClosed(String stamp);

    public void onFailure(String stamp, Throwable t);

}
