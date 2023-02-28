package com.bytehonor.sdk.beautify.websocket.stamp;

import java.util.concurrent.atomic.AtomicLong;

/**
 * @author lijianqiang
 *
 */
public class WssStampGenerator {

    private static final String PREFIX = "wss-stamp-";

    private static final AtomicLong AL = new AtomicLong(0);

    public static String id() {
        return new StringBuilder().append(PREFIX).append(AL.incrementAndGet()).toString();
    }
}
