package com.bytehonor.sdk.beautify.websocket.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.bytehonor.sdk.lang.spring.util.JacksonUtils;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * <pre>
 *  instType   String  产品类型
 *  instId    String  产品ID，如 BTC-USD-SWAP
 *  category  String  手续费档位，每个交易产品属于哪个档位手续费
 *  uly   String  合约标的指数，如 BTC-USD ，仅适用于交割/永续/期权
 *  baseCcy   String  交易货币币种，如 BTC-USDT 中BTC ，仅适用于币币
 *  quoteCcy  String  计价货币币种，如 BTC-USDT 中 USDT ，仅适用于币币
 *  settleCcy String  盈亏结算和保证金币种，如 BTC ，仅适用于 交割/永续/期权
 *  ctVal String  合约面值
 *  ctMult    String  合约乘数
 *  ctValCcy  String  合约面值计价币种
 *  optType   String  期权类型，C：看涨期权 P：看跌期权 ，仅适用于期权
 *  stk   String  行权价格， 仅适用于期权
 *  listTime  String  上线日期， 仅适用于 交割/永续/期权
 *  expTime   String  交割日期， 仅适用于 交割/期权
 *  lever String  杠杆倍数， 不适用于币币
 *  tickSz    String  下单价格精度，如 0.0001
 *  lotSz String  下单数量精度，如 1：BTC-USDT-200925 0.001：BTC-USDT
 *  minSz String  最小下单数量
 *  ctType    String  合约类型，linear：正向合约 inverse：反向合约
 *  alias String  合约日期别名
 *     this_week：本周
 *     next_week：次周
 *     quarter：季度
 *     next_quarter：次季度
 * 
 *     仅适用于交割
 *  state String  产品状态
 *     live：交易中
 *     suspend：暂停中
 *     expired：已过期
 *     preopen：预上线
 * </pre>
 * 
 * @author lijianqiang
 *
 */
public class OkxWssInstrument implements Serializable {

    private static final long serialVersionUID = -3636301803578230341L;

    /**
     * 产品类型
     */
    private String instType;
    /**
     * 产品ID，如 BTC-USD-SWAP
     */
    private String instId;
    /**
     * 手续费档位，每个交易产品属于哪个档位手续费
     */
    private String category;
    /**
     * 合约标的指数，如 BTC-USD ，仅适用于交割/永续/期权
     */
    private String uly;
    /**
     * 交易货币币种，如 BTC-USDT 中BTC ，仅适用于币币
     */
    private String baseCcy;
    /**
     * 计价货币币种，如 BTC-USDT 中 USDT ，仅适用于币币
     */
    private String quoteCcy;
    /**
     * 盈亏结算和保证金币种，如 BTC ，仅适用于 交割/永续/期权
     */
    private String settleCcy;
    /**
     * 合约面值
     */
    private String ctVal;
    /**
     * 合约乘数
     */
    private String ctMult;
    /**
     * 合约面值计价币种
     */
    private String ctValCcy;
    /**
     * 期权类型，C：看涨期权 P：看跌期权 ，仅适用于期权
     */
    private String optType;
    /**
     * 行权价格， 仅适用于期权
     */
    private String stk;
    /**
     * 上线日期， 仅适用于 交割/永续/期权
     */
    private String listTime;
    /**
     * 交割日期， 仅适用于 交割/期权
     */
    private String expTime;
    /**
     * 杠杆倍数， 不适用于币币
     */
    private String lever;
    /**
     * 下单价格精度，如 0.0001
     */
    private String tickSz;
    /**
     * 下单数量精度，如 1：BTC-USDT-200925 0.001：BTC-USDT
     */
    private String lotSz;
    /**
     * 最小下单数量
     */
    private String minSz;
    /**
     * 合约类型，linear：正向合约 inverse：反向合约
     */
    private String ctType;
    /**
     * 合约日期别名 this_week：本周 next_week：次周 quarter：季度 next_quarter：次季度
     * 
     * 仅适用于交割
     */
    private String alias;
    /**
     * 产品状态 live：交易中 suspend：暂停中 expired：已过期 preopen：预上线
     */
    private String state;
    
    public static OkxWssInstrument one(JsonNode jn) {
        OkxWssInstrument item = new OkxWssInstrument();
        item.setAlias(JacksonUtils.get(jn, "alias"));
        item.setBaseCcy(JacksonUtils.get(jn, "baseCcy"));
        item.setCategory(JacksonUtils.get(jn, "category"));
        item.setCtMult(JacksonUtils.get(jn, "ctMult"));
        item.setCtType(JacksonUtils.get(jn, "ctType"));
        item.setCtVal(JacksonUtils.get(jn, "ctVal"));
        item.setCtValCcy(JacksonUtils.get(jn, "ctValCcy"));
        item.setExpTime(JacksonUtils.get(jn, "expTime"));
        item.setInstId(JacksonUtils.get(jn, "instId"));
        item.setInstType(JacksonUtils.get(jn, "instType"));
        item.setLever(JacksonUtils.get(jn, "lever"));
        item.setListTime(JacksonUtils.get(jn, "listTime"));
        item.setLotSz(JacksonUtils.get(jn, "lotSz"));
        item.setMinSz(JacksonUtils.get(jn, "minSz"));
        item.setOptType(JacksonUtils.get(jn, "optType"));
        item.setQuoteCcy(JacksonUtils.get(jn, "quoteCcy"));
        item.setSettleCcy(JacksonUtils.get(jn, "settleCcy"));
        item.setState(JacksonUtils.get(jn, "state"));
        item.setStk(JacksonUtils.get(jn, "stk"));
        item.setTickSz(JacksonUtils.get(jn, "tickSz"));
        item.setUly(JacksonUtils.get(jn, "uly"));
        return item;
    }
    
    public static List<OkxWssInstrument> list(JsonNode jn) {
        List<OkxWssInstrument> items = new ArrayList<OkxWssInstrument>();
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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getUly() {
        return uly;
    }

    public void setUly(String uly) {
        this.uly = uly;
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
