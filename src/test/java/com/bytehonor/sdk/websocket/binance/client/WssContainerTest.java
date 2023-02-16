package com.bytehonor.sdk.websocket.binance.client;

import org.junit.Before;
import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.websocket.binance.constant.OkxConstants;
import com.bytehonor.sdk.websocket.binance.listener.DefaultWssListener;
import com.bytehonor.sdk.websocket.binance.util.OkxWssPublicChannelUtils;

public class WssContainerTest {

    private static final Logger LOG = LoggerFactory.getLogger(WssContainerTest.class);

    private static WssContainer CLIENT = null;

    @Before
    public void init() {
        CLIENT = new WssContainer(OkxConstants.WEB_SOCKET_PUBLIC, new DefaultWssListener());
        CLIENT.connect();
        try {
            Thread.sleep(500L);
        } catch (InterruptedException e) {
            LOG.error("sleep", e);
        }
    }

    @Test
    public void testConnect() {
        // 创建一个list集合，添加要订阅的频道名称

//        CLIENT.subscribe(OkexWssPublicChannelFactory.instrumentsAll());
//        CLIENT.subscribe(OkxWssPublicChannelUtils.tickers("BTC-USDT"));
        // 为保证测试方法不停，需要让线程延迟
        int i = 0;
        while (true) {
            try {
                Thread.sleep(1000L);
            } catch (final Exception e) {
                LOG.error("sleep", e);
            }
            if (i > 120) {
                break;
            }
        }
    }

}
