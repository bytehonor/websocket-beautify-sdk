package com.bytehonor.sdk.beautify.websocket.model;

import java.util.Map;

import com.bytehonor.sdk.beautify.websocket.constant.OkxConstants;
import com.bytehonor.sdk.beautify.websocket.util.OkxRequestUtils;
import com.bytehonor.sdk.lang.spring.core.MapCreator;
import com.bytehonor.sdk.lang.spring.util.JacksonUtils;

/**
 * <pre>
 * 参数名  类型  是否必须    描述
 * ccy String  否   币种名称，如 BTC
 * state   String  否   充值状态 0：等待确认 1：确认到账 2：充值成功
 * after   String  否   查询在此之前的内容，值为时间戳，Unix 时间戳为毫秒数格式，如 1597026383085
 * before  String  否   查询在此之后的内容，值为时间戳，Unix 时间戳为毫秒数格式，如 1597026383085
 * limit   string  否   返回的结果集数量，默认为 100，最大为 100
 * </pre>
 * 
 * @author lijianqiang
 *
 */
public class OkxAssertDepositHistoryRequest extends OkxRequest {

    /**
     * <pre>
     * 充值记录
     * 根据币种，充值状态，时间范围获取充值记录，按照时间倒序排列，默认返回 100 条数据。
     * </pre>
     */
    public static final String DEPOSIT_HISTORY = "/api/v5/asset/deposit-history";

    private String ccy;// String 否 币种名称，如 BTC
    private Integer state;// String 否 充值状态 0：等待确认 1：确认到账 2：充值成功
    private Long after;// String 否 查询在此之前的内容，值为时间戳，Unix 时间戳为毫秒数格式，如 1597026383085
    private Long before;// String 否 查询在此之后的内容，值为时间戳，Unix 时间戳为毫秒数格式，如 1597026383085
    private Integer limit;// string 否 返回的结果集数量，默认为 100，最大为 100

    @Override
    public Map<String, String> toParamsMap() {
        MapCreator holder = MapCreator.create().put("ccy", ccy).put("state", state).put("after", after)
                .put("before", before).put("limit", limit);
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

    public Integer getState() {
        return state;
    }

    public void setState(Integer state) {
        this.state = state;
    }

    public Long getAfter() {
        return after;
    }

    public void setAfter(Long after) {
        this.after = after;
    }

    public Long getBefore() {
        return before;
    }

    public void setBefore(Long before) {
        this.before = before;
    }

    public Integer getLimit() {
        return limit;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
    }

    @Override
    public String requestPath() {
        return DEPOSIT_HISTORY;
    }

    @Override
    public String method() {
        return OkxConstants.GET;
    }

}
