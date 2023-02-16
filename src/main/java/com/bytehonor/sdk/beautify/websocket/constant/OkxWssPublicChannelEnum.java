package com.bytehonor.sdk.beautify.websocket.constant;

/**
 * <pre>
 * 产品频道
 * 行情频道
 * 持仓总量频道
 * K线频道
 * 交易频道
 * 预估交割/行权价格频道
 * 标记价格频道
 * 标记价格K线频道
 * 限价频道
 * 深度频道
 * 期权定价频道
 * 资金费率频道
 * 指数K线频道
 * 指数行情频道
 * Status频道
 * 
 * 20210824
 * </pre>
 * 
 * 
 * @author lijianqiang
 *
 */
public enum OkxWssPublicChannelEnum {

    UNDEFINED("undefined", "UNDEFINED"),

    INSTRUMENTS("instruments", "产品频道"),

    TICKERS("tickers", "行情频道"),

    OPEN_INTEREST("open-interest", "持仓总量频道"),

    TRADES("trades", "交易频道"),

    FUNDING_RATE("funding-rate", "资金费率频道"),

    STATUS("status", "Status 频道"),

    ;

    private String key;

    private String name;

    private OkxWssPublicChannelEnum(String key, String name) {
        this.key = key;
        this.name = name;
    }

    public static OkxWssPublicChannelEnum keyOf(String key) {
        if (key == null) {
            return UNDEFINED;
        }
        for (OkxWssPublicChannelEnum sc : OkxWssPublicChannelEnum.values()) {
            if (key.equals(sc.getKey())) {
                return sc;
            }
        }
        return UNDEFINED;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
