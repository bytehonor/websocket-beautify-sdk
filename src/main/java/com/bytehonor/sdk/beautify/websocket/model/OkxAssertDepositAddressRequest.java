package com.bytehonor.sdk.beautify.websocket.model;

import java.util.Map;

import com.bytehonor.sdk.beautify.websocket.constant.OkxConstants;
import com.bytehonor.sdk.beautify.websocket.util.OkxRequestUtils;
import com.bytehonor.sdk.lang.spring.core.MapCreator;
import com.bytehonor.sdk.lang.spring.util.JacksonUtils;

/**
 * <pre>
 * 参数名  类型  是否必须    描述
 * ccy  String  是   币种，如BTC
 * </pre>
 * 
 * @author lijianqiang
 *
 */
public class OkxAssertDepositAddressRequest extends OkxRequest {

    /**
     * <pre>
     * 获取充值地址信息
     * 获取各个币种的充值地址，包括曾使用过的老地址。
     * </pre>
     */
    public static final String DEPOSIT_ADDRESS = "/api/v5/asset/deposit-address";

    /**
     * ccy String 是 币种，如BTC
     */
    private String ccy;

    @Override
    public Map<String, String> toParamsMap() {
        MapCreator holder = MapCreator.create().put("ccy", ccy);
        return holder.toMap();
    }

    @Override
    public String toGetString() {
        return OkxRequestUtils.toString(toParamsMap());
    }

    @Override
    public String toPostJson() {
        return JacksonUtils.toJson(this);
    }

    public String getCcy() {
        return ccy;
    }

    public void setCcy(String ccy) {
        this.ccy = ccy;
    }

    @Override
    public String requestPath() {
        return DEPOSIT_ADDRESS;
    }

    @Override
    public String method() {
        return OkxConstants.GET;
    }

}
