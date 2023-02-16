package com.bytehonor.sdk.beautify.websocket.model;

import java.util.ArrayList;
import java.util.List;

import com.bytehonor.sdk.lang.spring.getter.LongGetter;
import com.bytehonor.sdk.lang.spring.util.JacksonUtils;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * <pre>
 * K线数据
 * ["1597026383085", "8533.02", "8553.74", "8527.17", "8548.26", "45247", "529.5858061"]
 * 
 * ts String  开始时间，Unix时间戳的毫秒数格式，如 1597026383085
 * o String  开盘价格
 * h String  最高价格
 * l String  最低价格
 * c String  收盘价格
 * vol   String  交易量，以张为单位。 如果是衍生品合约，数值为合约的张数。如果是币币/币币杠杆，数值为交易货币的数量。
 * volCcy    String  交易量，以币为单位. 如果是衍生品合约，数值为结算货币的数量。如果是币币/币币杠杆，数值为计价货币的数量。
 * </pre>
 * 
 * @author lijianqiang
 *
 */
public class OkxMarketKline {

    private Long time;
    private String open;
    private String high;
    private String low;
    private String close;
    private String volume;
    private String volumeCcy;
    
    public static OkxMarketKline one(JsonNode jn) {
        OkxMarketKline item = new OkxMarketKline();
        item.setTime(LongGetter.optional(JacksonUtils.get(jn, 0)));
        item.setOpen(JacksonUtils.get(jn, 1));
        item.setHigh(JacksonUtils.get(jn, 2));
        item.setLow(JacksonUtils.get(jn, 3));
        item.setClose(JacksonUtils.get(jn, 4));
        item.setVolume(JacksonUtils.get(jn, 5));
        item.setVolumeCcy(JacksonUtils.get(jn, 6));
        return item;
    }
    
    public static List<OkxMarketKline> list(JsonNode jn) {
        List<OkxMarketKline> items = new ArrayList<OkxMarketKline>();
        int size = jn.size();
        for (int i = 0; i < size; i++) {
            items.add(one(jn.get(i)));
        }
        return items;
    }

    public Long getTime() {
        return time;
    }

    public void setTime(Long time) {
        this.time = time;
    }

    public String getOpen() {
        return open;
    }

    public void setOpen(String open) {
        this.open = open;
    }

    public String getHigh() {
        return high;
    }

    public void setHigh(String high) {
        this.high = high;
    }

    public String getLow() {
        return low;
    }

    public void setLow(String low) {
        this.low = low;
    }

    public String getClose() {
        return close;
    }

    public void setClose(String close) {
        this.close = close;
    }

    public String getVolume() {
        return volume;
    }

    public void setVolume(String volume) {
        this.volume = volume;
    }

    public String getVolumeCcy() {
        return volumeCcy;
    }

    public void setVolumeCcy(String volumeCcy) {
        this.volumeCcy = volumeCcy;
    }

}
