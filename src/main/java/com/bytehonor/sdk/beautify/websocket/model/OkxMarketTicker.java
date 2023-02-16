package com.bytehonor.sdk.beautify.websocket.model;

/**
 * <pre>
 * 参数名  类型  描述
 * instType    String  产品类型
 * instId  String  产品ID
 * last    String  最新成交价
 * lastSz  String  最新成交的数量
 * askPx   String  卖一价
 * askSz   String  卖一价的挂单数数量
 * bidPx   String  买一价
 * bidSz   String  买一价的挂单数量
 * open24h String  24小时开盘价
 * high24h String  24小时最高价
 * low24h  String  24小时最低价
 * volCcy24h   String  24小时成交量，以币为单位
 *   如果是衍生品合约，数值为结算货币的数量。
 *   如果是币币/币币杠杆，数值为计价货币的数量。
 * vol24h  String  24小时成交量，以张为单位
 *   如果是衍生品合约，数值为合约的张数。
 *   如果是币币/币币杠杆，数值为交易货币的数量。
 * sodUtc0 String  UTC 0 时开盘价
 * sodUtc8 String  UTC+8 时开盘价
 * ts  String  ticker数据产生时间，Unix时间戳的毫秒数格式，如 1597026383085
 * </pre>
 * 
 * @author lijianqiang
 *
 */
public class OkxMarketTicker {
    private String instType; // String 产品类型
    private String instId; // String 产品ID
    private String last; // String 最新成交价
    private String lastSz; // String 最新成交的数量
    private String askPx; // String 卖一价
    private String askSz; // String 卖一价的挂单数数量
    private String bidPx; // String 买一价
    private String bidSz; // String 买一价的挂单数量
    private String open24h; // String 24小时开盘价
    private String high24h; // String 24小时最高价
    private String low24h; // String 24小时最低价
    private String volCcy24h; // String 24小时成交量，以币为单位 如果是衍生品合约，数值为结算货币的数量。 如果是币币/币币杠杆，数值为计价货币的数量。
    private String vol24h; // String 24小时成交量，以张为单位 如果是衍生品合约，数值为合约的张数。 如果是币币/币币杠杆，数值为交易货币的数量。
    private String sodUtc0; // String UTC 0 时开盘价
    private String sodUtc8; // String UTC+8 时开盘价
    private String ts; // String ticker数据产生时间，Unix时间戳的毫秒数格式，如 1597026383085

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

    public String getLast() {
        return last;
    }

    public void setLast(String last) {
        this.last = last;
    }

    public String getLastSz() {
        return lastSz;
    }

    public void setLastSz(String lastSz) {
        this.lastSz = lastSz;
    }

    public String getAskPx() {
        return askPx;
    }

    public void setAskPx(String askPx) {
        this.askPx = askPx;
    }

    public String getAskSz() {
        return askSz;
    }

    public void setAskSz(String askSz) {
        this.askSz = askSz;
    }

    public String getBidPx() {
        return bidPx;
    }

    public void setBidPx(String bidPx) {
        this.bidPx = bidPx;
    }

    public String getBidSz() {
        return bidSz;
    }

    public void setBidSz(String bidSz) {
        this.bidSz = bidSz;
    }

    public String getOpen24h() {
        return open24h;
    }

    public void setOpen24h(String open24h) {
        this.open24h = open24h;
    }

    public String getHigh24h() {
        return high24h;
    }

    public void setHigh24h(String high24h) {
        this.high24h = high24h;
    }

    public String getLow24h() {
        return low24h;
    }

    public void setLow24h(String low24h) {
        this.low24h = low24h;
    }

    public String getVolCcy24h() {
        return volCcy24h;
    }

    public void setVolCcy24h(String volCcy24h) {
        this.volCcy24h = volCcy24h;
    }

    public String getVol24h() {
        return vol24h;
    }

    public void setVol24h(String vol24h) {
        this.vol24h = vol24h;
    }

    public String getSodUtc0() {
        return sodUtc0;
    }

    public void setSodUtc0(String sodUtc0) {
        this.sodUtc0 = sodUtc0;
    }

    public String getSodUtc8() {
        return sodUtc8;
    }

    public void setSodUtc8(String sodUtc8) {
        this.sodUtc8 = sodUtc8;
    }

    public String getTs() {
        return ts;
    }

    public void setTs(String ts) {
        this.ts = ts;
    }

}
