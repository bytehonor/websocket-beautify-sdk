package com.bytehonor.sdk.beautify.websocket.common.cache;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

import com.bytehonor.sdk.beautify.websocket.client.WebSocketClient;

/**
 * WebSocket 客户端注册缓存。
 * <p>
 * 以 stamp 为 key 保存当前活跃 client，客户端提交连接时注册、关闭时移除。
 * </p>
 *
 * @author lijianqiang
 *
 */
public final class WebSocketHolder {

    private final Map<String, WebSocketClient> map;

    private WebSocketHolder() {
        this.map = new ConcurrentHashMap<String, WebSocketClient>();
    }

    private static class LazyHolder {
        private static final WebSocketHolder SINGLE = new WebSocketHolder();
    }

    private static WebSocketHolder self() {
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

    private void doRemove(String stamp, WebSocketClient client) {
        Objects.requireNonNull(stamp, "stamp");

        if (client == null) {
            this.map.remove(stamp);
        } else {
            this.map.remove(stamp, client);
        }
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

    /**
     * 移除指定 stamp 对应的客户端；传入 client 时仅当当前实例一致才移除，避免误删新连接。
     *
     * @param stamp  连接标识
     * @param client 客户端实例，可为 null 表示按 stamp 直接移除
     */
    public static void remove(String stamp, WebSocketClient client) {
        self().doRemove(stamp, client);
    }

    public static List<String> stamps() {
        return self().doStamps();
    }
}
