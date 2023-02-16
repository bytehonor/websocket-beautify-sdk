package com.bytehonor.sdk.beautify.websocket.util;

import static org.junit.Assert.assertTrue;

import java.time.LocalDateTime;

import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OkxRequestUtilsTest {

    private static Logger LOG = LoggerFactory.getLogger(OkxRequestUtilsTest.class);

    @Test
    public void testUtcTime() {
        String ucTime = OkxRequestUtils.utcTime(LocalDateTime.now());
        LOG.info("ucTime:{}", ucTime);

        assertTrue("testUtcTime", ucTime != null);
    }

}
