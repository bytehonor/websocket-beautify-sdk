package com.bytehonor.sdk.beautify.websocket.model;

/**
 * <pre>
 * 返回参数
 * 参数名 类型  描述
 * ccy String  币种，如 BTC
 * bal String  余额
 * frozenBal   String  冻结（不可用）
 * availBal    String  可用余额
 * </pre>
 * 
 * @author lijianqiang
 *
 */
public class OkxAssertBalance {

    private String ccy;// String 币种，如 BTC
    private String bal;// String 余额
    private String frozenBal;// String 冻结（不可用）
    private String availBal;// String 可用余额

    public String getCcy() {
        return ccy;
    }

    public void setCcy(String ccy) {
        this.ccy = ccy;
    }

    public String getBal() {
        return bal;
    }

    public void setBal(String bal) {
        this.bal = bal;
    }

    public String getFrozenBal() {
        return frozenBal;
    }

    public void setFrozenBal(String frozenBal) {
        this.frozenBal = frozenBal;
    }

    public String getAvailBal() {
        return availBal;
    }

    public void setAvailBal(String availBal) {
        this.availBal = availBal;
    }

}
