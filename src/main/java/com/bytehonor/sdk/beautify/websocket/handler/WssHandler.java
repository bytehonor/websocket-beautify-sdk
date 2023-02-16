package com.bytehonor.sdk.beautify.websocket.handler;

import okhttp3.WebSocket;

public interface WssHandler {

    public void onOpen(WebSocket webSocket);

    public void onMessage(WebSocket webSocket, String text);

    public void onClosed();

    public void onFailure(Throwable t);

}
