package com.bytehonor.sdk.websocket.binance.client;

import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.websocket.binance.listener.DefaultWssListener;

public class WssContainerTest {

    private static final Logger LOG = LoggerFactory.getLogger(WssContainerTest.class);

    public static WssContainer CONTAINER = null;

    @Test
    public void testConnect() {
        WssContainer container = new WssContainer("wss://ws-api.binance.com:443/ws-api/v3", new DefaultWssListener());
        container.connect();
        try {
            Thread.sleep(1000L * 60);
        } catch (InterruptedException e) {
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
