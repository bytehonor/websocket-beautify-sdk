package com.bytehonor.sdk.beautify.websocket.api;

import java.util.List;

import com.bytehonor.sdk.beautify.websocket.model.OkxAssertBalance;
import com.bytehonor.sdk.beautify.websocket.model.OkxAssertBalanceRequest;
import com.bytehonor.sdk.beautify.websocket.model.OkxAssertCurrency;
import com.bytehonor.sdk.beautify.websocket.model.OkxAssertCurrencyRequest;
import com.bytehonor.sdk.beautify.websocket.model.OkxAssertDepositAddress;
import com.bytehonor.sdk.beautify.websocket.model.OkxAssertDepositAddressRequest;
import com.bytehonor.sdk.beautify.websocket.model.OkxAssertDepositHistory;
import com.bytehonor.sdk.beautify.websocket.model.OkxAssertDepositHistoryRequest;
import com.bytehonor.sdk.beautify.websocket.model.OkxResponse;
import com.bytehonor.sdk.beautify.websocket.model.OkxSecret;
import com.bytehonor.sdk.beautify.websocket.util.OkxRequestUtils;
import com.bytehonor.sdk.beautify.websocket.util.OkxResponseUtils;
import com.bytehonor.sdk.lang.spring.util.JacksonUtils;
import com.fasterxml.jackson.core.type.TypeReference;

/**
 * <pre>
 * 资金
 * 资金功能模块下的API接口需要身份验证。
 * 
 * 获取币种列表
 * 获取资金账户余额
 * 资金划转
 * 资金流水查询
 * 获取充值地址信息
 * 获取充值记录
 * 提币
 * 获取提币记录
 * 余币宝申购/赎回
 * 获取余币宝余额
 * 
 * https://www.okx.com/docs-v5/zh/?java#rest-api-funding
 * 20220421
 * 20210824
 * 
 * </pre>
 * 
 * @author lijianqiang
 *
 */
public class OkxFundingApi {

    /**
     * <pre>
     * 获取充值地址信息
     * 获取各个币种的充值地址，包括曾使用过的老地址。
     * 
     * IOTA充值地址不能重复使用！在向IOTA地址发起充值后，再次充值到此相同地址将不会被确认到账。
     * 限速： 6次/s
     * HTTP请求
     * GET /api/v5/asset/deposit-address
     * 
     * 请求参数
     * 参数  类型  是否必须    描述
     * ccy String  是   币种，如BTC
     * 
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
     */
    public static List<OkxAssertDepositAddress> listDepositAddress(OkxAssertDepositAddressRequest request,
            OkxSecret secret) {
        String result = OkxRequestUtils.httpGet(request, secret);

        OkxResponse<List<OkxAssertDepositAddress>> response = JacksonUtils.fromJson(result,
                new TypeReference<OkxResponse<List<OkxAssertDepositAddress>>>() {
                });

        return OkxResponseUtils.getData(response);
    }

    /**
     * <pre>
     * 获取资金账户余额信息
     * 获取资金账户所有资产列表，查询各币种的余额、冻结和可用等信息。
     * 只返回余额大于0的币资产信息。
     * 
     * 限速： 6次/s
     * HTTP请求
     * GET /api/v5/asset/balances
     * 
     * 请求参数
     * 参数  类型  是否必须    描述
     * ccy String  否   币种，如 BTC
     * 支持多币种查询（不超过20个），币种之间逗号分隔
     * 
     * 返回参数
     * 参数名 类型  描述
     * ccy String  币种，如 BTC
     * bal String  余额
     * frozenBal   String  冻结（不可用）
     * availBal    String  可用余额
     * </pre>
     * 
     * @return
     */
    public static List<OkxAssertBalance> listBalance(OkxAssertBalanceRequest request, OkxSecret secret) {
        String result = OkxRequestUtils.httpGet(request, secret);

        OkxResponse<List<OkxAssertBalance>> response = JacksonUtils.fromJson(result,
                new TypeReference<OkxResponse<List<OkxAssertBalance>>>() {
                });

        return OkxResponseUtils.getData(response);
    }

    /**
     * <pre>
     * 获取币种列表
     * 获取平台所有币种列表。并非所有币种都可被用于交易。
     * 限速： 6 次/s
     * HTTP 请求
     * GET /api/v5/asset/currencies
     * 
     * 请求参数
     * 无
     * 返回参数
     * 参数名 类型  描述
     * ccy String  币种名称，如 BTC
     * name    String  币种中文名称，不显示则无对应名称
     * chain   String  有的币种下有多个链，必须要做区分，如USDT下有USDT-ERC20，USDT-TRC20，USDT-OMNI三个链
     * canDep  Boolean 是否可充值，false表示不可链上充值，true表示可以链上充值
     * canWd   Boolean 是否可提币，false表示不可链上提币，true表示可以链上提币
     * canInternal Boolean 是否可内部转账，false表示不可内部转账，true表示可以内部转账
     * minWd   String  币种最小提币量
     * minFee  String  最小提币手续费数量
     * maxFee  String  最大提币手续费数量
     * </pre>
     * 
     * @return
     */
    public static List<OkxAssertCurrency> listCurrency(OkxSecret secret) {
        String result = OkxRequestUtils.httpGet(new OkxAssertCurrencyRequest(), secret);

        OkxResponse<List<OkxAssertCurrency>> response = JacksonUtils.fromJson(result,
                new TypeReference<OkxResponse<List<OkxAssertCurrency>>>() {
                });

        return OkxResponseUtils.getData(response);
    }

    /**
     * <pre>
     * 充值记录
     * 根据币种，充值状态，时间范围获取充值记录，按照时间倒序排列，默认返回 100 条数据。
     * 
     * 限速： 6 次/s
     * HTTP 请求
     * GET /api/v5/asset/deposit-history
     * 
     * 请求参数
     * 参数名 类型  是否必须    描述
     * ccy String  否   币种名称，如 BTC
     * state   String  否   充值状态 0：等待确认 1：确认到账 2：充值成功
     * after   String  否   查询在此之前的内容，值为时间戳，Unix 时间戳为毫秒数格式，如 1597026383085
     * before  String  否   查询在此之后的内容，值为时间戳，Unix 时间戳为毫秒数格式，如 1597026383085
     * limit   string  否   返回的结果集数量，默认为 100，最大为 100
     * </pre>
     */
    public static List<OkxAssertDepositHistory> listDepositHistory(OkxAssertDepositHistoryRequest request,
            OkxSecret secret) {
        String result = OkxRequestUtils.httpGet(request, secret);

        OkxResponse<List<OkxAssertDepositHistory>> response = JacksonUtils.fromJson(result,
                new TypeReference<OkxResponse<List<OkxAssertDepositHistory>>>() {
                });

        return OkxResponseUtils.getData(response);
    }

}
