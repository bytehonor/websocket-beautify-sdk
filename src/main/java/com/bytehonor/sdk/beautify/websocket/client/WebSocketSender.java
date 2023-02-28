package com.bytehonor.sdk.beautify.websocket.client;

import java.util.Objects;

import com.bytehonor.sdk.beautify.websocket.exception.WebSocketBeautifyException;

/**
 * @author lijianqiang
 *
 */
public class WebSocketSender {

    public static void send(String stamp, String text) {
        Objects.requireNonNull(stamp, "stamp");
        if (text == null || text.isEmpty()) {
            return;
        }

        WebSocketClient client = WebSocketClientHolder.get(stamp);
        if (client == null) {
            throw new WebSocketBeautifyException("no client, stamp:" + stamp);
        }
        client.send(text);
    }
}
