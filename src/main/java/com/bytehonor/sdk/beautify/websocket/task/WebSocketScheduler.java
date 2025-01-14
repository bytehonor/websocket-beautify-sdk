package com.bytehonor.sdk.beautify.websocket.task;

import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import org.springframework.scheduling.concurrent.CustomizableThreadFactory;

public class WebSocketScheduler {

    private static final String NAMED = "web-socket-scheduler-";

    private final ScheduledExecutorService service;

    private WebSocketScheduler() {
        this.service = Executors.newScheduledThreadPool(1, new CustomizableThreadFactory(NAMED));
    }

    private static class LazyHolder {
        private static WebSocketScheduler SINGLE = new WebSocketScheduler();
    }

    private static WebSocketScheduler self() {
        return LazyHolder.SINGLE;
    }

    private void scheduleAtFixedRate(WebSocketTask task, long delayMillis, long intervalMillis) {
        // 第二个参数为首次执行的延时时间，第三个参数为定时执行的间隔时间
        service.scheduleAtFixedRate(task, delayMillis, intervalMillis, TimeUnit.MILLISECONDS);
    }

    /**
     * 毫秒
     * 
     * @param task
     * @param delayMillis
     * @param intervalMillis
     */
    public static void schedule(WebSocketTask task, long delayMillis, long intervalMillis) {
        Objects.requireNonNull(task, "task");

        self().scheduleAtFixedRate(task, delayMillis, intervalMillis);
    }
}
