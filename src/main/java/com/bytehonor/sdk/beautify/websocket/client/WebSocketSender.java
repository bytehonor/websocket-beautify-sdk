package com.bytehonor.sdk.beautify.websocket.client;

import java.util.Objects;

import com.bytehonor.sdk.beautify.websocket.exception.WebSocketBeautifyException;

public class WebSocketSender {

    public static void send(String channel, String text) {
        Objects.requireNonNull(channel, "channel");
        WebSocketClient client = WebSocketClientHolder.get(channel);
        if (client == null) {
            throw new WebSocketBeautifyException("no client, channel:" + channel);
        }
        client.send(text);
    }
}
