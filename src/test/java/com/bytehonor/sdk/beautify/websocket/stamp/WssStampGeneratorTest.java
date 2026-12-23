package com.bytehonor.sdk.beautify.websocket.stamp;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WssStampGeneratorTest {

    private static final Logger LOG = LoggerFactory.getLogger(WssStampGeneratorTest.class);

    @Test
    public void test() {
        for (int i = 0; i < 1000; i++) {
            LOG.info("i:{}, id:{}", i, WssStampGenerator.id());
        }
    }

}
