package com.bytehonor.sdk.beautify.websocket.common.task;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * WebSocket SDK 内部安全任务基类。
 * <p>
 * run() 统一捕获异常，子类只需实现 handle()。
 * </p>
 *
 * @author lijianqiang
 *
 */
public abstract class WebSocketTask implements Runnable {

    private static final Logger LOG = LoggerFactory.getLogger(WebSocketTask.class);

    @Override
    public final void run() {
        try {
            handle();
        } catch (Exception e) {
            LOG.error("WebSocketTask error, task:{}", getClass().getSimpleName(), e);
        }
    }

    /**
     * 子类实际执行逻辑，抛出的异常会被 run() 捕获并记录。
     */
    public abstract void handle();
}
