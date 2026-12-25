package com.bytehonor.sdk.beautify.websocket.common.stamp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

public class WssStampGeneratorTest {

    @Test
    public void testUniqueAndPrefix() {
        String first = WssStampGenerator.id();
        String second = WssStampGenerator.id();
        assertEquals(true, first.startsWith("wss-stamp-"));
        assertNotEquals(first, second);
    }
}
