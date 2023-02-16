package com.bytehonor.sdk.beautify.websocket.api;

import static org.junit.Assert.assertTrue;

import java.util.List;

import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.beautify.websocket.constant.OkxInstTypeEnum;
import com.bytehonor.sdk.beautify.websocket.model.OkxMarketTicker;

public class OkxMarketDataApiTest {

    private static Logger LOG = LoggerFactory.getLogger(OkxMarketDataApiTest.class);

    @Test
    public void testListTicker() {

        List<OkxMarketTicker> tickers = OkxMarketDataApi.listTicker(OkxInstTypeEnum.FUTURES.getKey(), null);

        LOG.info("size:{}", tickers.size());
        for (OkxMarketTicker ticker : tickers) {
            if (ticker.getInstId().startsWith("BTC-") == false) {
                continue;
            }
            LOG.info("type:{}, id:{}", ticker.getInstType(), ticker.getInstId());
        }

        assertTrue("testListTicker", true);
    }

//    @Test
    public void testGetTicker() {
        OkxMarketTicker ticker1 = OkxMarketDataApi.getTicker("BTC-USDT-210924");
        LOG.info("ticker1, id:{}", ticker1.getInstId());
        OkxMarketTicker ticker2 = OkxMarketDataApi.getTicker("BTC-USD-210924");
        LOG.info("ticker2, id:{}", ticker2.getInstId());
        assertTrue("testGetTicker", true);
    }

}
