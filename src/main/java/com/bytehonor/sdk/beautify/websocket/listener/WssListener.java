package com.bytehonor.sdk.beautify.websocket.listener;

public interface WssListener {

    public void onOpen();

    public void onMessage(String text);

    public void onClosed();

    public void onFailure(Throwable t);

}
