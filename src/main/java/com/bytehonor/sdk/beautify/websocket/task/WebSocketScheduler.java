package com.bytehonor.sdk.beautify.websocket.task;

import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final class WebSocketScheduler {

    private final ScheduledExecutorService service;

    private WebSocketScheduler() {
        service = Executors.newSingleThreadScheduledExecutor();
    }

    private static class LazyHolder {
        private static WebSocketScheduler SINGLE = new WebSocketScheduler();
    }

    private static WebSocketScheduler self() {
        return LazyHolder.SINGLE;
    }

    public static void schedule(Runnable command, long delayMillis, long periodMillis) {
        self().doSchedule(command, delayMillis, periodMillis);
    }

    private void doSchedule(Runnable command, long delayMillis, long periodMillis) {
        Objects.requireNonNull(command, "command");
        // 第二个参数为首次执行的延时时间，第三个参数为定时执行的间隔时间
        service.scheduleAtFixedRate(command, delayMillis, periodMillis, TimeUnit.MILLISECONDS);
    }
}
