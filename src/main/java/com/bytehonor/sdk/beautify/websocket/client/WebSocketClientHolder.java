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

    private void doPut(String stamp, WebSocketClient client) {
        Objects.requireNonNull(stamp, "stamp");
        Objects.requireNonNull(client, "client");

        this.map.put(stamp, client);
    }

    private WebSocketClient doGet(String stamp) {
        Objects.requireNonNull(stamp, "stamp");

        return this.map.get(stamp);
    }

    private void doRemove(String stamp) {
        Objects.requireNonNull(stamp, "stamp");

        this.map.remove(stamp);
    }

    private List<String> doStamps() {
        List<String> list = new ArrayList<String>();
        for (Entry<String, WebSocketClient> entry : map.entrySet()) {
            list.add(entry.getKey());
        }
        return list;
    }

    public static void put(String stamp, WebSocketClient client) {
        self().doPut(stamp, client);
    }

    public static WebSocketClient get(String stamp) {
        return self().doGet(stamp);
    }

    public static void remove(String stamp) {
        self().doRemove(stamp);
    }

    public static List<String> stamps() {
        return self().doStamps();
    }
}
