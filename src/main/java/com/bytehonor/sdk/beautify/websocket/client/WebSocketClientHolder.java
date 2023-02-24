package com.bytehonor.sdk.beautify.websocket.client;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author lijianqiang
 *
 */
public final class WebSocketClientHolder {

    private final Map<String, WebSocketClient> map;

    private WebSocketClientHolder() {
        this.map = new ConcurrentHashMap<String, WebSocketClient>();
    }

    private static class LazyHolder {
        private static WebSocketClientHolder SINGLE = new WebSocketClientHolder();
    }

    private static WebSocketClientHolder self() {
        return LazyHolder.SINGLE;
    }

    private void doPut(String channel, WebSocketClient client) {
        Objects.requireNonNull(channel, "channel");
        Objects.requireNonNull(client, "client");

        this.map.put(channel, client);
    }

    private WebSocketClient doGet(String channel) {
        Objects.requireNonNull(channel, "channel");

        return this.map.get(channel);
    }

    private void doRemove(String channel) {
        Objects.requireNonNull(channel, "channel");

        this.map.remove(channel);
    }

    private List<String> doChannels() {
        List<String> list = new ArrayList<String>();
        for (Entry<String, WebSocketClient> entry : map.entrySet()) {
            list.add(entry.getKey());
        }
        return list;
    }

    public static void put(String channel, WebSocketClient client) {
        self().doPut(channel, client);
    }

    public static WebSocketClient get(String channel) {
        return self().doGet(channel);
    }

    public static void remove(String channel) {
        self().doRemove(channel);
    }

    public static List<String> channels() {
        return self().doChannels();
    }
}
