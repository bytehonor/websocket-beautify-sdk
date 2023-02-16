package com.bytehonor.sdk.beautify.websocket.model;

import java.util.Map;

import com.bytehonor.sdk.beautify.websocket.constant.OkxConstants;
import com.bytehonor.sdk.beautify.websocket.util.OkxRequestUtils;
import com.bytehonor.sdk.lang.spring.core.MapCreator;
import com.bytehonor.sdk.lang.spring.util.JacksonUtils;

/**
 * <pre>
 * 参数名  类型  是否必须    描述
 * ccy  String  否   币种，如 BTC 支持多币种查询（不超过20个），币种之间逗号分隔
 * </pre>
 * 
 * @author lijianqiang
 *
 */
public class OkxAssertBalanceRequest extends OkxRequest {

    /**
     * <pre>
     * 获取资金账户余额信息
     * 获取资金账户所有资产列表，查询各币种的余额、冻结和可用等信息。
     * </pre>
     */
    public static final String BALANCES = "/api/v5/asset/balances";

    /**
     * ccy String 否 币种，如 BTC 支持多币种查询（不超过20个），币种之间逗号分隔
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
        return BALANCES;
    }

    @Override
    public String method() {
        return OkxConstants.GET;
    }

}
