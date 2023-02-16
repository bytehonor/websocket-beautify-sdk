package com.bytehonor.sdk.beautify.websocket.model;

import java.util.ArrayList;
import java.util.List;

import com.bytehonor.sdk.lang.spring.util.JacksonUtils;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * <pre>
 * 资金费率频道
 * 获取合约资金费率，一分钟推送一次数据
 * </pre>
 * 
 * @author lijianqiang
 *
 */
public class OkxWssFundingRate {

    /**
     * 产品类型，SWAP
     */
    private String instType;
    /**
     * 产品ID，如 BTC-USD-SWAP
     */
    private String instId;
    /**
     * 资金费率
     */
    private String fundingRate;
    /**
     * 下一期预测资金费率
     */
    private String nextFundingRate;
    /**
     * 最新的到期结算的资金费时间，Unix时间戳的毫秒数格式，如 1597026383085
     */
    private String fundingTime;

    public static OkxWssFundingRate one(JsonNode jn) {
        OkxWssFundingRate item = new OkxWssFundingRate();
        item.setInstType(JacksonUtils.get(jn, "instType"));
        item.setInstId(JacksonUtils.get(jn, "instId"));
        item.setFundingRate(JacksonUtils.get(jn, "fundingRate"));
        item.setNextFundingRate(JacksonUtils.get(jn, "nextFundingRate"));
        item.setFundingTime(JacksonUtils.get(jn, "fundingTime"));
        return item;
    }
    
    public static List<OkxWssFundingRate> list(JsonNode jn) {
        List<OkxWssFundingRate> items = new ArrayList<OkxWssFundingRate>();
        int size = jn.size();
        for (int i = 0; i < size; i++) {
            items.add(one(jn.get(i)));
        }
        return items;
    }

    public String getInstType() {
        return instType;
    }

    public void setInstType(String instType) {
        this.instType = instType;
    }

    public String getInstId() {
        return instId;
    }

    public void setInstId(String instId) {
        this.instId = instId;
    }

    public String getFundingRate() {
        return fundingRate;
    }

    public void setFundingRate(String fundingRate) {
        this.fundingRate = fundingRate;
    }

    public String getNextFundingRate() {
        return nextFundingRate;
    }

    public void setNextFundingRate(String nextFundingRate) {
        this.nextFundingRate = nextFundingRate;
    }

    public String getFundingTime() {
        return fundingTime;
    }

    public void setFundingTime(String fundingTime) {
        this.fundingTime = fundingTime;
    }

}
