package com.bytehonor.sdk.beautify.websocket.model;

/**
 * <pre>
 * 参数名  类型  描述
 * ccy String  币种名称，如 BTC
 * name    String  币种中文名称，不显示则无对应名称
 * chain   String  币种链信息 有的币种下有多个链，必须要做区分，如USDT下有USDT-ERC20，USDT-TRC20，USDT-Omni多个链
 * canDep  Boolean 是否可充值，false表示不可链上充值，true表示可以链上充值
 * canWd   Boolean 是否可提币，false表示不可链上提币，true表示可以链上提币
 * canInternal Boolean 是否可内部转账，false表示不可内部转账，true表示可以内部转账
 * minWd   String  币种最小提币量
 * minFee  String  最小提币手续费数量
 * maxFee  String  最大提币手续费数量
 * </pre>
 * 
 * @author lijianqiang
 *
 */
public class OkxAssertCurrency {
    private String ccy;// String 币种名称，如 BTC
    private String name;// String 币种中文名称，不显示则无对应名称
    private String chain;// String 有的币种下有多个链，必须要做区分，如USDT下有USDT-ERC20，USDT-TRC20，USDT-OMNI三个链
    private Boolean canDep;// Boolean 是否可充值，false表示不可链上充值，true表示可以链上充值
    private Boolean canWd;// Boolean 是否可提币，false表示不可链上提币，true表示可以链上提币
    private Boolean canInternal;// Boolean 是否可内部转账，false表示不可内部转账，true表示可以内部转账
    private String minWd;// String 币种最小提币量
    private String minFee;// String 最小提币手续费数量
    private String maxFee;// String 最大提币手续费数量

    public String getCcy() {
        return ccy;
    }

    public void setCcy(String ccy) {
        this.ccy = ccy;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getChain() {
        return chain;
    }

    public void setChain(String chain) {
        this.chain = chain;
    }

    public Boolean getCanDep() {
        return canDep;
    }

    public void setCanDep(Boolean canDep) {
        this.canDep = canDep;
    }

    public Boolean getCanWd() {
        return canWd;
    }

    public void setCanWd(Boolean canWd) {
        this.canWd = canWd;
    }

    public Boolean getCanInternal() {
        return canInternal;
    }

    public void setCanInternal(Boolean canInternal) {
        this.canInternal = canInternal;
    }

    public String getMinWd() {
        return minWd;
    }

    public void setMinWd(String minWd) {
        this.minWd = minWd;
    }

    public String getMinFee() {
        return minFee;
    }

    public void setMinFee(String minFee) {
        this.minFee = minFee;
    }

    public String getMaxFee() {
        return maxFee;
    }

    public void setMaxFee(String maxFee) {
        this.maxFee = maxFee;
    }

}
