package com.bytehonor.sdk.beautify.websocket.common.core;

import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.beautify.websocket.client.WebSocketClient;
import com.bytehonor.sdk.beautify.websocket.common.cache.WebSocketHolder;
import com.bytehonor.sdk.beautify.websocket.common.exception.WebSocketBeautifyException;

/**
 * WebSocket 消息发送器。
 * <p>
 * {@link #send(String, String)} 在客户端不存在、未连接或发送队列拒绝时抛出异常；
 * {@link #add(String, String)} 为安全发送，失败只记录日志。
 * </p>
 *
 * @author lijianqiang
 *
 */
public final class WebSocketMessageSender {

    private static final Logger LOG = LoggerFactory.getLogger(WebSocketMessageSender.class);

    private WebSocketMessageSender() {
    }

    /**
     * 发送文本消息，客户端不存在或未连接时抛出异常。
     *
     * @param stamp 连接标识
     * @param text  文本消息
     */
    public static void send(String stamp, String text) {
        Objects.requireNonNull(stamp, "stamp");
        Objects.requireNonNull(text, "text");
        if (text.isEmpty()) {
            throw new IllegalArgumentException("text must not be empty");
        }

        WebSocketClient client = WebSocketHolder.get(stamp);
        if (client == null) {
            throw new WebSocketBeautifyException("no client, stamp:" + stamp);
        }
        client.send(text);
    }

    /**
     * 安全发送文本消息，异常仅记录日志。
     *
     * @param stamp 连接标识
     * @param text  文本消息
     */
    public static void add(String stamp, String text) {
        Objects.requireNonNull(stamp, "stamp");
        try {
            send(stamp, text);
        } catch (Exception e) {
            LOG.error("send message failed, stamp:{}, error:{}", stamp, e.getMessage());
        }
    }
}
