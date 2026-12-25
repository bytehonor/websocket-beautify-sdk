package com.bytehonor.sdk.beautify.websocket.client;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.beautify.websocket.common.cache.WebSocketHolder;
import com.bytehonor.sdk.beautify.websocket.common.core.WebSocketMessageSender;
import com.bytehonor.sdk.beautify.websocket.common.exception.WebSocketBeautifyException;

public class WebSocketClientTest {

    private static final Logger LOG = LoggerFactory.getLogger(WebSocketClientTest.class);

    @Test
    public void testCloseRemovesHolderAndRejectsSend() {
        WebSocketClient client = WebSocketClient.builder("wss://example.com/ws").build();
        String stamp = client.getStamp();
        assertFalse(client.isConnected());
        assertThrows(WebSocketBeautifyException.class, () -> client.send("hello"));
        client.close();
        assertNull(WebSocketHolder.get(stamp));
        assertThrows(WebSocketBeautifyException.class, () -> WebSocketMessageSender.send(stamp, "hello"));
        // 关闭后重复 close / run 安全且不再注册
        client.close();
        client.run();
        assertNull(WebSocketHolder.get(stamp));
        assertFalse(client.isConnected());
        assertTrue(stamp.startsWith("wss-stamp-"));
    }

    @Test
    public void testSenderRequiresKnownClient() {
        assertThrows(NullPointerException.class, () -> WebSocketMessageSender.send(null, "hello"));
        assertThrows(WebSocketBeautifyException.class, () -> WebSocketMessageSender.send("missing-stamp", "hello"));
        assertThrows(IllegalArgumentException.class, () -> WebSocketMessageSender.send("missing-stamp", ""));
        // add 为安全发送，不抛异常
        WebSocketMessageSender.add("missing-stamp", "hello");
    }

    @Test
    @Tag("network")
    public void testNetworkConnectManual() {
        WebSocketClient client = WebSocketClient.builder("wss://ws-api.binance.com:443/ws-api/v3")
                .listener(new WebSocketClientListener() {
                    @Override
                    public void onOpen(String stamp) {
                        LOG.info("network test onOpen stamp:{}", stamp);
                    }
                }).consumer((stamp, text) -> LOG.info("network test message stamp:{}, text:{}", stamp, text)).build();
        try {
            client.run();
            Thread.sleep(3000L);
        } catch (Exception e) {
            LOG.error("network test error", e);
        } finally {
            client.close();
        }
    }
}
