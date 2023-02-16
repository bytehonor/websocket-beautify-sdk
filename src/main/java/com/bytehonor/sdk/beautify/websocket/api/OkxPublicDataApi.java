package com.bytehonor.sdk.beautify.websocket.api;

import java.util.List;
import java.util.Objects;

import com.bytehonor.sdk.beautify.websocket.client.OkxApiHttpClient;
import com.bytehonor.sdk.beautify.websocket.constant.OkxConstants;
import com.bytehonor.sdk.beautify.websocket.constant.OkxInstTypeEnum;
import com.bytehonor.sdk.beautify.websocket.model.OkxPublicInstrument;
import com.bytehonor.sdk.beautify.websocket.model.OkxResponse;
import com.bytehonor.sdk.beautify.websocket.util.OkxResponseUtils;
import com.bytehonor.sdk.lang.spring.core.MapCreator;
import com.bytehonor.sdk.lang.spring.util.JacksonUtils;
import com.fasterxml.jackson.core.type.TypeReference;

/**
 * <pre>
 * 公共数据
 * 公共数据功能模块下的API接口不需要身份验证。
 * 
 * 获取交易产品基础信息
 * 获取交割和行权记录
 * 获取持仓总量
 * 获取永续合约当前资金费率
 * 获取永续合约历史资金费率
 * 获取限价
 * 获取期权定价
 * 获取预估交割/行权价格
 * 获取免息额度和币种折算率等级
 * 获取系统时间
 * 获取平台公共爆仓单信息
 * 获取标记价格
 * 获取衍生品仓位档位
 * 获取杠杆利率和借币限额
 * 获取衍生品标的指数
 * 
 * https://www.okx.com/docs-v5/zh/?java#rest-api-public-data
 * 20220421
 * 20210824
 * </pre>
 * 
 * @author lijianqiang
 *
 */
public class OkxPublicDataApi {

    private static final String MARKET_LIST_INSTRUMENT = "/api/v5/public/instruments";

    private static final TypeReference<OkxResponse<List<OkxPublicInstrument>>> TYPE_INSTRUMENTS = new TypeReference<OkxResponse<List<OkxPublicInstrument>>>() {
    };

    /**
     * <pre>
     * 获取交易产品基础信息
     * 
     * 参数名  类型  是否必须    描述
     * instType    String  是   产品类型
     *                          SPOT：币币
     *                          SWAP：永续合约
     *                          FUTURES：交割合约
     *                          OPTION：期权
     * uly String  可选  合约标的指数，仅适用于交割/永续/期权，期权必填
     * instId  String  否   产品ID
     * </pre>
     * 
     * @return
     */
    public static List<OkxPublicInstrument> listInstrument(String instType, String uly, String instId) {
        Objects.requireNonNull(instType, "instType");
        if (OkxInstTypeEnum.OPTION.getKey().equals(instType)) {
            Objects.requireNonNull(uly, "uly");
        }

        MapCreator holder = MapCreator.create().put("instType", instType).put("uly", uly).put("instId", instId);
        String result = OkxApiHttpClient.get(OkxConstants.HOST_REST + MARKET_LIST_INSTRUMENT, holder.toMap());

        OkxResponse<List<OkxPublicInstrument>> response = JacksonUtils.fromJson(result, TYPE_INSTRUMENTS);

        return OkxResponseUtils.getData(response);
    }
}
