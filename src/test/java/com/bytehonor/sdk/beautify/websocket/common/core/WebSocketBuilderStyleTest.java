package com.bytehonor.sdk.beautify.websocket.common.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.bytehonor.sdk.beautify.websocket.client.WebSocketClient;

public class WebSocketBuilderStyleTest {

    @Test
    public void testDuplicateConsumerRejectedAtBuild() {
        WebSocketConsumer consumer = (stamp, text) -> {
        };
        WebSocketClient.Builder builder = WebSocketClient.builder("wss://example.com/ws")
                .consumer(consumer)
                .consumer(consumer);
        assertThrows(IllegalStateException.class, builder::build);
    }

    @Test
    public void testNullConsumerRejected() {
        assertThrows(NullPointerException.class, () -> WebSocketClient.builder("wss://example.com/ws").consumer(null));
        assertThrows(NullPointerException.class,
                () -> WebSocketClient.builder("wss://example.com/ws").consumers(Arrays.asList((WebSocketConsumer) null)));
        assertThrows(NullPointerException.class,
                () -> WebSocketClient.builder("wss://example.com/ws").listener(null));
    }

    @Test
    public void testInvalidUrlRejected() {
        assertThrows(IllegalArgumentException.class, () -> WebSocketClient.builder(""));
        assertThrows(NullPointerException.class, () -> WebSocketClient.builder((String) null));
    }

    @Test
    public void testInvalidHeartbeatRejected() {
        WebSocketClient.Builder builder = WebSocketClient.builder("wss://example.com/ws");
        assertThrows(NullPointerException.class, () -> builder.heartbeat((String) null, 1000L, 1000L));
        assertThrows(NullPointerException.class, () -> builder.heartbeat((java.util.function.Supplier<String>) null, 1000L, 1000L));
        assertThrows(IllegalArgumentException.class, () -> builder.heartbeat("", 1000L, 1000L));
        assertThrows(IllegalArgumentException.class, () -> builder.heartbeat("ping", -1L, 1000L));
        assertThrows(IllegalArgumentException.class, () -> builder.heartbeat("ping", 0L, 0L));
    }

    @Test
    public void testConsumerOrderAndIsolation() {
        List<String> hits = new ArrayList<String>();
        WebSocketConsumer first = (stamp, text) -> {
            hits.add("first:" + stamp + ":" + text);
            throw new RuntimeException("boom");
        };
        WebSocketConsumer second = (stamp, text) -> hits.add("second:" + stamp + ":" + text);

        WebSocketMessageDispatcher dispatcher = WebSocketMessageDispatcher.of(Arrays.asList(first, second));
        dispatcher.onMessage("s1", "hello");
        assertEquals(Arrays.asList("first:s1:hello", "second:s1:hello"), hits);

        dispatcher.onMessage("s1", null);
        assertEquals(2, hits.size());
    }

    @Test
    public void testBinaryDispatch() {
        List<String> hits = new ArrayList<String>();
        WebSocketConsumer consumer = new WebSocketConsumer() {
            @Override
            public void consume(String stamp, String text) {
            }

            @Override
            public void consumeBinary(String stamp, byte[] bytes) {
                hits.add(stamp + ":" + bytes.length);
            }
        };
        WebSocketMessageDispatcher dispatcher = WebSocketMessageDispatcher.of(Collections.singletonList(consumer));
        dispatcher.onBinary("s2", new byte[] { 1, 2, 3 });
        assertEquals(1, hits.size());
        assertTrue(hits.get(0).equals("s2:3"));
    }
}
