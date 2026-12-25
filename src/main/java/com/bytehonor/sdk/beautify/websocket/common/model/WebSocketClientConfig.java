package com.bytehonor.sdk.beautify.websocket.common.model;

import java.util.function.Supplier;

/**
 * WebSocket 客户端配置。
 * <p>
 * 心跳文本与重连检测周期由协议层通过 Builder 显式配置，SDK 内部只负责按固定间隔
 * 发送文本心跳并在断线时自动重连。
 * </p>
 *
 * @author lijianqiang
 *
 */
public class WebSocketClientConfig {

    /**
     * 默认首次心跳延迟，单位：毫秒。
     */
    public static final long DEFAULT_HEARTBEAT_DELAY_MILLIS = 1000L * 15;

    /**
     * 默认心跳与重连检测间隔，单位：毫秒。
     */
    public static final long DEFAULT_HEARTBEAT_INTERVAL_MILLIS = 1000L * 45;

    /**
     * 心跳文本，为空时只做断线重连检测，不发送心跳帧。
     */
    private String heartbeatText;

    /**
     * 动态心跳文本提供者，适用于每次心跳都需要生成新请求 id 的协议。
     */
    private Supplier<String> heartbeatSupplier;

    /**
     * 首次心跳延迟时间，单位：毫秒。
     */
    private long heartbeatDelayMillis;

    /**
     * 心跳与重连检测间隔时间，单位：毫秒。
     */
    private long heartbeatIntervalMillis;

    public WebSocketClientConfig() {
        this.heartbeatText = null;
        this.heartbeatSupplier = null;
        this.heartbeatDelayMillis = DEFAULT_HEARTBEAT_DELAY_MILLIS;
        this.heartbeatIntervalMillis = DEFAULT_HEARTBEAT_INTERVAL_MILLIS;
    }

    /**
     * 返回本次心跳需要发送的文本；未配置心跳时返回 null。
     *
     * @return 心跳文本
     */
    public String heartbeat() {
        if (heartbeatSupplier != null) {
            return heartbeatSupplier.get();
        }
        return heartbeatText;
    }

    public String getHeartbeatText() {
        return heartbeatText;
    }

    public void setHeartbeatText(String heartbeatText) {
        this.heartbeatText = heartbeatText;
        this.heartbeatSupplier = null;
    }

    public Supplier<String> getHeartbeatSupplier() {
        return heartbeatSupplier;
    }

    public void setHeartbeatSupplier(Supplier<String> heartbeatSupplier) {
        this.heartbeatSupplier = heartbeatSupplier;
        this.heartbeatText = null;
    }

    public long getHeartbeatDelayMillis() {
        return heartbeatDelayMillis;
    }

    public void setHeartbeatDelayMillis(long heartbeatDelayMillis) {
        this.heartbeatDelayMillis = heartbeatDelayMillis;
    }

    public long getHeartbeatIntervalMillis() {
        return heartbeatIntervalMillis;
    }

    public void setHeartbeatIntervalMillis(long heartbeatIntervalMillis) {
        this.heartbeatIntervalMillis = heartbeatIntervalMillis;
    }

}
