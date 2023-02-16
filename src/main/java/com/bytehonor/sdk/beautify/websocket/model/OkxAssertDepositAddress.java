package com.bytehonor.sdk.beautify.websocket.model;

/**
 * <pre>
 * 返回参数
 * 参数名 类型  描述
 * addr    String  充值地址
 * tag String  部分币种充值需要标签，若不需要则不返回此字段
 * memo    String  部分币种充值需要标签，若不需要则不返回此字段
 * pmtId   String  部分币种充值需要此字段（payment_id），若不需要则不返回此字段
 * ccy String  币种，如BTC
 * to  String  转入账户 1：币币 3：交割合约 6：资金账户 9：永续合约 12：期权 18：统一账户
 * selected    Boolean 该地址是否为页面选中的地址
 * </pre>
 * 
 * @author lijianqiang
 *
 */
public class OkxAssertDepositAddress {
    private String addr;// String 充值地址
    private String tag;// String 部分币种充值需要标签，若不需要则不返回此字段
    private String memo;// String 部分币种充值需要标签，若不需要则不返回此字段
    private String pmtId;// String 部分币种充值需要此字段（payment_id），若不需要则不返回此字段
    private String ccy;// String 币种，如BTC
    private String to;// String 转入账户 1：币币 3：交割合约 6：资金账户 9：永续合约 12：期权 18：统一账户
    private String selected;// Boolean 该地址是否为页面选中的地址

    public String getAddr() {
        return addr;
    }

    public void setAddr(String addr) {
        this.addr = addr;
    }

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public String getPmtId() {
        return pmtId;
    }

    public void setPmtId(String pmtId) {
        this.pmtId = pmtId;
    }

    public String getCcy() {
        return ccy;
    }

    public void setCcy(String ccy) {
        this.ccy = ccy;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public String getSelected() {
        return selected;
    }

    public void setSelected(String selected) {
        this.selected = selected;
    }

}
