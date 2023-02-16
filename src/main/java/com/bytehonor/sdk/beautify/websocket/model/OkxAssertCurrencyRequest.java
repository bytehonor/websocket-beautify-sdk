package com.bytehonor.sdk.beautify.websocket.model;

import java.util.HashMap;
import java.util.Map;

import com.bytehonor.sdk.beautify.websocket.constant.OkxConstants;

/**
 * <pre>
 * 无参数
 * </pre>
 * 
 * @author lijianqiang
 *
 */
public class OkxAssertCurrencyRequest extends OkxRequest {

    /**
     * <pre>
     * 获取币种列表
     * 获取平台所有币种列表。并非所有币种都可被用于交易。
     * </pre>
     */
    public static final String CURRENCY = "/api/v5/asset/currencies";

    @Override
    public Map<String, String> toParamsMap() {
        return new HashMap<String, String>();
    }

    @Override
    public String toGetString() {
        return "";
    }

    @Override
    public String toPostJson() {
        return "{}";
    }

    @Override
    public String requestPath() {
        return CURRENCY;
    }

    @Override
    public String method() {
        return OkxConstants.GET;
    }

}
