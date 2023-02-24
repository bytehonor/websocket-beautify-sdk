package com.bytehonor.sdk.beautify.websocket.channel;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

/**
 * @author lijianqiang
 *
 */
public class WssChannelGenerator {

    /** 数字与字母字典 */
    private static final char[] LETTER_AND_DIGIT = ("0123456789abcdefghijklmnopqrstuvwxyz").toCharArray();

    /** 数字与字母字典长度 */
    private static final int LETTER_AND_DIGIT_LENGTH = LETTER_AND_DIGIT.length;

    private static final String PREFIX = "wss-channel-";

    private final AtomicLong atomic = new AtomicLong(0);

    private WssChannelGenerator() {
    }

    private String getId() {
        long val = atomic.incrementAndGet();
        return new StringBuilder().append(PREFIX).append(val).toString();
    }

    private static class LazyHolder {
        private static WssChannelGenerator SINGLE = new WssChannelGenerator();
    }

    private static WssChannelGenerator self() {
        return LazyHolder.SINGLE;
    }

    public static String id() {
        return self().getId();
    }

    /**
     * 取得随机字符串
     * 
     * @param len 随机数长度
     * @return 生成的随机数
     */
    public static String string(int len) {
        if (len < 1) {
            return "";
        }
        Random random = new Random(System.nanoTime());
        StringBuilder sb = new StringBuilder(len);
        for (int i = 0; i < len; i++) {
            sb.append(LETTER_AND_DIGIT[random.nextInt(LETTER_AND_DIGIT_LENGTH)]);
        }
        return sb.toString();
    }
}
