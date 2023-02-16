package com.bytehonor.sdk.beautify.websocket.model;

public class OkxPublicInstrument {

    private String instType;// String 产品类型
    private String instId;// String 产品id， 如 BTC-USD-SWAP
    private String uly;// String 合约标的指数，如 BTC-USD，仅适用于交割/永续/期权
    private String category;// String 手续费档位，每个交易产品属于哪个档位手续费
    private String baseCcy;// String 交易货币币种，如 BTC-USDT 中的 BTC ，仅适用于币币
    private String quoteCcy;// String 计价货币币种，如 BTC-USDT 中的USDT ，仅适用于币币
    private String settleCcy;// String 盈亏结算和保证金币种，如 BTC 仅适用于交割/永续/期权
    private String ctVal;// String 合约面值，仅适用于交割/永续/期权
    private String ctMult;// String 合约乘数，仅适用于交割/永续/期权
    private String ctValCcy;// String 合约面值计价币种，仅适用于交割/永续/期权
    private String optType;// String 期权类型，C或P 仅适用于期权
    private String stk;// String 行权价格，仅适用于期权
    private String listTime;// String 上线日期 Unix时间戳的毫秒数格式，如 1597026383085
    private String expTime;// String 交割/行权日期，仅适用于交割 和 期权 Unix时间戳的毫秒数格式，如 1597026383085
    private String lever;// String 杠杆倍数，不适用于币币，用于区分币币和币币杠杆
    private String tickSz;// String 下单价格精度，如 0.0001
    private String lotSz;// String 下单数量精度，如 BTC-USDT-SWAP：1
    private String minSz;// String 最小下单数量
    private String ctType;// String linear：正向合约 inverse：反向合约 仅交割/永续有效
    private String alias;// String 合约日期别名 this_week：本周 next_week：次周 quarter：季度 next_quarter：次季度 仅适用于交割
    private String state;// String 产品状态 live：交易中 suspend：暂停中 preopen：预上线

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

    public String getUly() {
        return uly;
    }

    public void setUly(String uly) {
        this.uly = uly;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getBaseCcy() {
        return baseCcy;
    }

    public void setBaseCcy(String baseCcy) {
        this.baseCcy = baseCcy;
    }

    public String getQuoteCcy() {
        return quoteCcy;
    }

    public void setQuoteCcy(String quoteCcy) {
        this.quoteCcy = quoteCcy;
    }

    public String getSettleCcy() {
        return settleCcy;
    }

    public void setSettleCcy(String settleCcy) {
        this.settleCcy = settleCcy;
    }

    public String getCtVal() {
        return ctVal;
    }

    public void setCtVal(String ctVal) {
        this.ctVal = ctVal;
    }

    public String getCtMult() {
        return ctMult;
    }

    public void setCtMult(String ctMult) {
        this.ctMult = ctMult;
    }

    public String getCtValCcy() {
        return ctValCcy;
    }

    public void setCtValCcy(String ctValCcy) {
        this.ctValCcy = ctValCcy;
    }

    public String getOptType() {
        return optType;
    }

    public void setOptType(String optType) {
        this.optType = optType;
    }

    public String getStk() {
        return stk;
    }

    public void setStk(String stk) {
        this.stk = stk;
    }

    public String getListTime() {
        return listTime;
    }

    public void setListTime(String listTime) {
        this.listTime = listTime;
    }

    public String getExpTime() {
        return expTime;
    }

    public void setExpTime(String expTime) {
        this.expTime = expTime;
    }

    public String getLever() {
        return lever;
    }

    public void setLever(String lever) {
        this.lever = lever;
    }

    public String getTickSz() {
        return tickSz;
    }

    public void setTickSz(String tickSz) {
        this.tickSz = tickSz;
    }

    public String getLotSz() {
        return lotSz;
    }

    public void setLotSz(String lotSz) {
        this.lotSz = lotSz;
    }

    public String getMinSz() {
        return minSz;
    }

    public void setMinSz(String minSz) {
        this.minSz = minSz;
    }

    public String getCtType() {
        return ctType;
    }

    public void setCtType(String ctType) {
        this.ctType = ctType;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

}
