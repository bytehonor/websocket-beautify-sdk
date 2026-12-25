# websocket-beautify-sdk

bytehonor websocket protocol SDK.

## features

- OkHttp based WebSocket client with shared OkHttpClient
- Lifecycle listener + explicit consumer registration
- Configurable text heartbeat with automatic reconnect
- Safe exception isolation for listener/consumer callbacks
- Dynamic URL supplier for expiring signed URLs

## explicit usage

```java
WebSocketClient client = WebSocketClient.builder("wss://example.com/ws")
    .listener(new WebSocketClientListener() {
        @Override
        public void onOpen(String stamp) {
            WebSocketMessageSender.send(stamp, "hello");
        }

        @Override
        public void onClosed(String stamp, int code, String reason) {
        }

        @Override
        public void onError(String stamp, Throwable error) {
        }
    })
    .consumer(new WebSocketConsumer() {
        @Override
        public void consume(String stamp, String text) {
            // handle message
        }
    })
    .header("X-MBX-APIKEY", apiKey)
    .heartbeat("ping", 15_000L, 25_000L)
    .build();
client.run(); // or builder.start()
```

Dynamic URL:

```java
WebSocketClient client = WebSocketClient.builder(() -> signedUrl())
    .consumer((stamp, text) -> {
        // handle message
    })
    .build();
```

Only `listener(...)` and `consumer(...)` / `consumers(...)` are exposed by the builder; the
internal handler/adapter APIs are package-private inside the SDK.

## layout

- `client/WebSocketClient`, `WebSocketClientListener`, `DefaultWebSocketClientListener`
- `common/core/WebSocketConsumer`, `WebSocketMessageDispatcher`, `WebSocketMessageSender`
- `common/cache/WebSocketHolder`
- `common/model/WebSocketClientConfig`, `WssMessage`
- `common/task/WebSocketTask`, `WebSocketTaskScheduler`
- `common/stamp/WssStampGenerator`
- `common/exception/WebSocketBeautifyException`
