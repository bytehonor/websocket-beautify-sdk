package com.bytehonor.sdk.websocket.binance.listener;

public interface WssListener {

    public void onOpen();

    public void onMessage(String text);

    public void onClosed();

    public void onFailure(Throwable t);

}
