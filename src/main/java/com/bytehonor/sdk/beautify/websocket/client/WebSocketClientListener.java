package com.bytehonor.sdk.beautify.websocket.client;

/**
 * WebSocket 客户端生命周期监听器。
 * <p>
 * 只负责连接生命周期和异常回调，不处理业务消息；业务消息通过 Builder 显式注册
 * {@link com.bytehonor.sdk.beautify.websocket.common.core.WebSocketConsumer} 处理。
 * 所有方法默认空实现，按需覆盖即可。
 * </p>
 *
 * @author lijianqiang
 *
 */
public interface WebSocketClientListener {

    /**
     * 客户端连接建立后触发。
     *
     * @param stamp 连接标识
     */
    default void onOpen(String stamp) {
    }

    /**
     * 客户端连接关闭后触发。
     *
     * @param stamp  连接标识
     * @param code   关闭状态码
     * @param reason 关闭原因
     */
    default void onClosed(String stamp, int code, String reason) {
    }

    /**
     * 客户端连接或处理异常时触发。
     *
     * @param stamp 连接标识
     * @param error 异常对象
     */
    default void onError(String stamp, Throwable error) {
    }
}
