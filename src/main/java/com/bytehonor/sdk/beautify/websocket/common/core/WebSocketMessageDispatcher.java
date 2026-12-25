package com.bytehonor.sdk.beautify.websocket.common.core;

import java.util.List;
import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * WebSocket 消息分发器。
 * <p>
 * 将入站文本/二进制消息按注册顺序分发给消费者；单个消费者抛出的异常只记录日志，
 * 不会中断其它消费者，也不会导致连接被拆掉。
 * </p>
 *
 * @author lijianqiang
 *
 */
public final class WebSocketMessageDispatcher {

    private static final Logger LOG = LoggerFactory.getLogger(WebSocketMessageDispatcher.class);

    private final WebSocketConsumerRegistry registry;

    public WebSocketMessageDispatcher() {
        this.registry = new WebSocketConsumerRegistry();
    }

    public static WebSocketMessageDispatcher of(List<WebSocketConsumer> consumers) {
        Objects.requireNonNull(consumers, "consumers");
        WebSocketMessageDispatcher dispatcher = new WebSocketMessageDispatcher();
        for (WebSocketConsumer consumer : consumers) {
            dispatcher.addConsumer(consumer);
        }
        return dispatcher;
    }

    /**
     * 注册业务消费者。
     *
     * @param consumer 消息消费者
     */
    public final void addConsumer(WebSocketConsumer consumer) {
        this.registry.add(consumer);
    }

    /**
     * 分发一条文本消息。
     *
     * @param stamp 连接标识
     * @param text  文本消息
     */
    public final void onMessage(String stamp, String text) {
        if (text == null) {
            LOG.warn("message text null, stamp:{}", stamp);
            return;
        }
        for (WebSocketConsumer consumer : registry.consumers()) {
            try {
                consumer.consume(stamp, text);
            } catch (Exception e) {
                LOG.error("consumer consume error, stamp:{}, consumer:{}", stamp,
                        consumer.getClass().getSimpleName(), e);
            }
        }
    }

    /**
     * 分发一条二进制消息。
     *
     * @param stamp 连接标识
     * @param bytes 二进制消息
     */
    public final void onBinary(String stamp, byte[] bytes) {
        if (bytes == null) {
            LOG.warn("message bytes null, stamp:{}", stamp);
            return;
        }
        for (WebSocketConsumer consumer : registry.consumers()) {
            try {
                consumer.consumeBinary(stamp, bytes);
            } catch (Exception e) {
                LOG.error("consumer consumeBinary error, stamp:{}, consumer:{}", stamp,
                        consumer.getClass().getSimpleName(), e);
            }
        }
    }
}
