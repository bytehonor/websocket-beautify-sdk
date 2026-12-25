package com.bytehonor.sdk.beautify.websocket.client;

/**
 * 客户端内部回调接口，仅供 SDK 内部适配器与 WebSocket 事件桥接使用，不对外暴露。
 *
 * @author lijianqiang
 *
 */
interface WebSocketClientHandler {

    /**
     * 客户端连接建立后触发。
     *
     * @param stamp 连接标识
     */
    public void onOpen(String stamp);

    /**
     * 客户端连接关闭后触发。
     *
     * @param stamp  连接标识
     * @param code   关闭状态码
     * @param reason 关闭原因
     */
    public void onClosed(String stamp, int code, String reason);

    /**
     * 客户端连接或处理异常时触发。
     *
     * @param stamp 连接标识
     * @param error 异常对象
     */
    public void onError(String stamp, Throwable error);

    /**
     * 收到文本消息时触发。
     *
     * @param stamp 连接标识
     * @param text  文本消息
     */
    public void onMessage(String stamp, String text);

    /**
     * 收到二进制消息时触发。
     *
     * @param stamp 连接标识
     * @param bytes 二进制消息
     */
    public void onBinary(String stamp, byte[] bytes);
}
