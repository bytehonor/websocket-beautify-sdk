package com.bytehonor.sdk.beautify.websocket.common.core;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * WebSocketConsumer 注册表。
 * <p>
 * 保持消费者注册顺序，支持运行期并发读取；同一消费者实例重复注册会立即抛出异常。
 * </p>
 *
 * @author lijianqiang
 *
 */
public class WebSocketConsumerRegistry {

    private final List<WebSocketConsumer> consumers;

    public WebSocketConsumerRegistry() {
        this.consumers = new CopyOnWriteArrayList<WebSocketConsumer>();
    }

    /**
     * 注册消费者，同一实例重复注册会立即抛出异常。
     *
     * @param consumer 消息消费者
     */
    public void add(WebSocketConsumer consumer) {
        Objects.requireNonNull(consumer, "consumer");
        if (consumers.contains(consumer)) {
            throw new IllegalStateException("consumer already registered, consumer:" + consumer.getClass().getName());
        }
        consumers.add(consumer);
    }

    /**
     * 返回当前已注册消费者的有序快照。
     *
     * @return 消费者列表
     */
    public List<WebSocketConsumer> consumers() {
        return consumers;
    }
}
