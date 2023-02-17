package com.bytehonor.sdk.beautify.websocket.client;

import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WebSocketClientTest {

    private static final Logger LOG = LoggerFactory.getLogger(WebSocketClientTest.class);

    public static WebSocketClient CONTAINER = null;

    @Test
    public void testConnect() {
        WebSocketClient client = new WebSocketClient("wss://ws-api.binance.com:443/ws-api/v3");
        try {
            client.connect();
        } catch (Exception e) {
            LOG.error("error", e);
        }

        try {
            Thread.sleep(1000L * 5);
        } catch (Exception e) {
            LOG.error("sleep", e);
        }
//        {
//            "id": "187d3cb2-942d-484c-8271-4e2141bbadb1",
//            "method": "time"
//          }
//        Map<String, String> map = new HashMap<String, String>();
//        map.put("id", "wss-" + System.currentTimeMillis());
//        map.put("method", "time");
//        String json = JacksonUtils.toJson(map);
        String json = "{\"method\":\"time\",\"id\":\"wss-1676599231841\"}";
        client.send(json);

        try {
            Thread.sleep(1000L * 60);
        } catch (Exception e) {
            LOG.error("sleep", e);
        }
    }

//    @Test
//    public void testConnect() {
//        // 创建一个list集合，添加要订阅的频道名称
//
////        CLIENT.subscribe(OkexWssPublicChannelFactory.instrumentsAll());
////        CLIENT.subscribe(OkxWssPublicChannelUtils.tickers("BTC-USDT"));
//        // 为保证测试方法不停，需要让线程延迟
//        int i = 0;
//        while (true) {
//            try {
//                Thread.sleep(1000L);
//            } catch (final Exception e) {
//                LOG.error("sleep", e);
//            }
//            if (i > 120) {
//                break;
//            }
//        }
//    }

}
