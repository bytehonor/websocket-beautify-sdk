package com.bytehonor.sdk.beautify.websocket.util;

import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.beautify.websocket.exception.OkxApiSdkException;
import com.bytehonor.sdk.beautify.websocket.model.OkxResponse;

public class OkxResponseUtils {

    private static final Logger LOG = LoggerFactory.getLogger(OkxResponseUtils.class);

    public static String OK_CODE = "0";

    public static <T> T getData(OkxResponse<T> response) {
        Objects.requireNonNull(response, "response");

        if (OK_CODE.equals(response.getCode()) == false) {
            LOG.error("code:{}, msg:{}", response.getCode(), response.getMsg());
            throw new OkxApiSdkException(response.getMsg());
        }
        return response.getData();
    }

}
