package com.bytehonor.sdk.beautify.websocket.channel;

import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ChannelGeneratorTest {

    private static final Logger LOG = LoggerFactory.getLogger(ChannelGeneratorTest.class);
    
    @Test
    public void test() {
        for (int i=0;i<1000;i++) {
            LOG.info("i:{}, id:{}", i, ChannelGenerator.id());
        }
    }

}
