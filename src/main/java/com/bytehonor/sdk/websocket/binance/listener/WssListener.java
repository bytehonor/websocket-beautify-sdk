package com.bytehonor.sdk.websocket.binance.listener;

public interface WssListener {

    public void onOpen();

    public void onClosed();

    public void onError(Throwable t);
}
