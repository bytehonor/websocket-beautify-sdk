package com.bytehonor.sdk.beautify.websocket.model;

/**
 * <pre>
 * 返回参数
 * 参数名 类型  描述
 * ccy String  币种名称，如 BTC
 * amt String  充值数量
 * from    String  充值地址，只显示内部账户转账地址，不显示区块链充值地址
 * to  String  到账地址
 * txId    String  区块转账哈希记录
 * ts  String  充值到账时间，Unix 时间戳的毫秒数格式，如 1597026383085
 * state   String  充值状态 0：等待确认 1：确认到账 2：充值成功
 * depId   String  充值记录 ID
 * </pre>
 * 
 * @author lijianqiang
 *
 */
public class OkxAssertDepositHistory {

    /**
     * String 币种名称，如 BTC
     */
    private String ccy;
    /**
     * String 充值数量
     */
    private String amt;
    /**
     * String 充值地址，只显示内部账户转账地址，不显示区块链充值地址
     */
    private String from;
    /**
     * String 到账地址
     */
    private String to;
    /**
     * String 区块转账哈希记录
     */
    private String txId;
    /**
     * String 充值到账时间，Unix 时间戳的毫秒数格式，如 1597026383085
     */
    private String ts;
    /**
     * String 充值状态 0：等待确认 1：确认到账 2：充值成功
     */
    private String state;
    /**
     * String 充值记录 ID
     */
    private String depId;

    public String getCcy() {
        return ccy;
    }

    public void setCcy(String ccy) {
        this.ccy = ccy;
    }

    public String getAmt() {
        return amt;
    }

    public void setAmt(String amt) {
        this.amt = amt;
    }

    public String getFrom() {
        return from;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public String getTxId() {
        return txId;
    }

    public void setTxId(String txId) {
        this.txId = txId;
    }

    public String getTs() {
        return ts;
    }

    public void setTs(String ts) {
        this.ts = ts;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getDepId() {
        return depId;
    }

    public void setDepId(String depId) {
        this.depId = depId;
    }

}
