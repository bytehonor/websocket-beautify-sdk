package com.bytehonor.sdk.beautify.websocket.channel;

import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WssChannelGeneratorTest {

    private static final Logger LOG = LoggerFactory.getLogger(WssChannelGeneratorTest.class);
    
    @Test
    public void test() {
        for (int i=0;i<1000;i++) {
            LOG.info("i:{}, id:{}", i, WssChannelGenerator.id());
        }
    }

}
