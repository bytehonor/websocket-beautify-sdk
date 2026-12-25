package com.bytehonor.sdk.beautify.websocket.client;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 默认客户端生命周期监听器。
 * <p>
 * 仅记录连接生命周期和异常日志。
 * </p>
 *
 * @author lijianqiang
 *
 */
public class DefaultWebSocketClientListener implements WebSocketClientListener {

    private static final Logger LOG = LoggerFactory.getLogger(DefaultWebSocketClientListener.class);

    @Override
    public void onOpen(String stamp) {
        LOG.info("WebSocket onOpen stamp:{}", stamp);
    }

    @Override
    public void onClosed(String stamp, int code, String reason) {
        LOG.warn("WebSocket onClosed stamp:{}, code:{}, reason:{}", stamp, code, reason);
    }

    @Override
    public void onError(String stamp, Throwable error) {
        LOG.error("WebSocket onError stamp:{}", stamp, error);
    }
}
