package com.bytehonor.sdk.beautify.websocket.client;

import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.beautify.websocket.util.OkxWssPublicChannelUtils;
import com.google.common.collect.Sets;

public class OkxWebSocketContanierTest {

    private static final Logger LOG = LoggerFactory.getLogger(OkxWebSocketContanierTest.class);

    @Test
    public void testPublicConnect() {
        OkxWebSocketContanier.connect();

        try {
            Thread.sleep(500L);
        } catch (InterruptedException e) {
            LOG.error("sleep", e);
        }

        OkxWebSocketContanier.subscribe(OkxWssPublicChannelUtils.status());
        OkxWebSocketContanier.subscribe(OkxWssPublicChannelUtils.fundingRates(Sets.newHashSet("BTC-USD-SWAP")));
//        OkexWebSocketContanier.subscribe(OkexWssPublicChannelFactory.tickers("BTC-USDT"));
//        OkexWebSocketContanier.subscribe(OkexWssPublicChannelFactory.openInterest(Sets.newHashSet("BTC-USD-SWAP")));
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
