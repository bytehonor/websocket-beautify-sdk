package com.bytehonor.sdk.beautify.websocket.task;

import com.bytehonor.sdk.lang.spring.thread.SafeTask;

public class OkxTaskBuilder {

    public static SafeTask clientPing() {
        return new OkxClientPingTask();
    }
}
