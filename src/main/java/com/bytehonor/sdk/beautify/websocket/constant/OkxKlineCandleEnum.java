package com.bytehonor.sdk.beautify.websocket.constant;

/**
 * <pre>
 * K线类型
 * 
 * candle1Y
 * candle6M candle3M candle1M
 * candle1W
 * candle1D candle2D candle3D candle5D
 * candle12H candle6H candle4H candle2H candle1H
 * candle30m candle15m candle5m candle3m candle1m
 * </pre>
 * 
 * @author lijianqiang
 *
 */
public enum OkxKlineCandleEnum {

    UNDEFINED("undefined", "UNDEFINED"),

    candle1Y("candle1Y", "candle1Y"),

    candle6M("candle6M", "candle6M"), candle3M("candle3M", "candle3M"), candle1M("candle1M", "candle1M"),

    candle1W("candle1W", "candle1W"),

    candle1D("candle1D", "candle1D"), candle2D("candle2D", "candle2D"), candle3D("candle3D", "candle3D"),
    candle5D("candle5D", "candle5D"),

    candle12H("candle12H", "candle12H"), candle6H("candle6H", "candle6H"), candle4H("candle4H", "candle4H"),
    candle2H("candle2H", "candle2H"), candle1H("candle1H", "candle1H"),

    candle30m("candle30m", "candle30m"), candle15m("candle15m", "candle15m"), candle5m("candle5m", "candle5m"),
    candle3m("candle3m", "candle3m"), candle1m("candle1m", "candle1m"),;

    private String key;

    private String name;

    private OkxKlineCandleEnum(String key, String name) {
        this.key = key;
        this.name = name;
    }

    public static OkxKlineCandleEnum keyOf(String key) {
        if (key == null) {
            return UNDEFINED;
        }
        for (OkxKlineCandleEnum sc : OkxKlineCandleEnum.values()) {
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
