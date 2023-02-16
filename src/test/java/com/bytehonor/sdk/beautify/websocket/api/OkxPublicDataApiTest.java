package com.bytehonor.sdk.beautify.websocket.api;

import java.util.List;

import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.beautify.websocket.constant.OkxInstTypeEnum;
import com.bytehonor.sdk.beautify.websocket.model.OkxPublicInstrument;

public class OkxPublicDataApiTest {

    private static Logger LOG = LoggerFactory.getLogger(OkxPublicDataApiTest.class);

    @Test
    public void testListInstrument() {

        List<OkxPublicInstrument> list = OkxPublicDataApi.listInstrument(OkxInstTypeEnum.FUTURES.getKey(), null, null);

        LOG.info("size:{}", list.size());
        for (OkxPublicInstrument item : list) {
            if (item.getInstId().startsWith("BTC-") == false) {
                continue;
            }
            LOG.info("alias:{}, type:{}, id:{}", item.getAlias(), item.getInstType(), item.getInstId());
        }
    }

}
