package com.bytehonor.sdk.beautify.websocket.client;

import java.util.Objects;

import com.bytehonor.sdk.beautify.websocket.exception.WebSocketBeautifyException;

/**
 * @author lijianqiang
 *
 */
public class WebSocketSender {

    public static void send(String channel, String text) {
        Objects.requireNonNull(channel, "channel");
        if (text == null || text.isEmpty()) {
            return;
        }

        WebSocketClient client = WebSocketClientHolder.get(channel);
        if (client == null) {
            throw new WebSocketBeautifyException("no client, channel:" + channel);
        }
        client.send(text);
    }
}
