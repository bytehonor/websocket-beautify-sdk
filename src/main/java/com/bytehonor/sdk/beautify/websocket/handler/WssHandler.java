package com.bytehonor.sdk.beautify.websocket.handler;

public interface WssHandler {

    public void onOpen(String channel);

    public void onMessage(String channel, String text);

    public void onClosed(String channel);

    public void onFailure(String channel, Throwable t);

}
