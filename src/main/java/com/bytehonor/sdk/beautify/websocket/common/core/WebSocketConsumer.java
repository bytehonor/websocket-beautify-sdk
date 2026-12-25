package com.bytehonor.sdk.beautify.websocket.common.core;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 业务消息消费者。
 * <p>
 * 每条文本消息到达时分发给消费者处理；二进制帧默认记录告警日志，协议层可按需覆盖
 * {@link #consumeBinary(String, byte[])}。
 * </p>
 *
 * @author lijianqiang
 *
 */
public interface WebSocketConsumer {

    static final Logger LOG = LoggerFactory.getLogger(WebSocketConsumer.class);

    /**
     * 消费一条文本消息。
     *
     * @param stamp 连接标识
     * @param text  文本消息
     */
    public void consume(String stamp, String text);

    /**
     * 消费一条二进制消息，默认记录告警日志避免静默丢失。
     *
     * @param stamp 连接标识
     * @param bytes 二进制消息
     */
    default void consumeBinary(String stamp, byte[] bytes) {
        LOG.warn("binary message unsupported, stamp:{}, bytes:{}", stamp, bytes == null ? 0 : bytes.length);
    }
}
