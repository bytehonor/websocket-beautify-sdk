package com.bytehonor.sdk.beautify.websocket.common.stamp;

import java.util.concurrent.atomic.AtomicLong;

/**
 * WebSocket 连接标识生成器。
 *
 * @author lijianqiang
 *
 */
public class WssStampGenerator {

    private static final String PREFIX = "wss-stamp-";

    private static final AtomicLong AL = new AtomicLong(0);

    private WssStampGenerator() {
    }

    public static String id() {
        return new StringBuilder().append(PREFIX).append(AL.incrementAndGet()).toString();
    }
}
