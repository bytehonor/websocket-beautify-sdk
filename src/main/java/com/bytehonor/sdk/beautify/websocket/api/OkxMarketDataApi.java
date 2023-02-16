package com.bytehonor.sdk.beautify.websocket.api;

import java.util.List;
import java.util.Objects;

import org.springframework.util.CollectionUtils;

import com.bytehonor.sdk.beautify.websocket.client.OkxApiHttpClient;
import com.bytehonor.sdk.beautify.websocket.constant.OkxConstants;
import com.bytehonor.sdk.beautify.websocket.model.OkxMarketKline;
import com.bytehonor.sdk.beautify.websocket.model.OkxMarketTicker;
import com.bytehonor.sdk.beautify.websocket.model.OkxResponse;
import com.bytehonor.sdk.beautify.websocket.util.OkxResponseUtils;
import com.bytehonor.sdk.lang.spring.core.MapCreator;
import com.bytehonor.sdk.lang.spring.util.JacksonUtils;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * 
 * <pre>
 * 行情数据
 * 行情数据功能模块下的API接口不需要身份验证。
 * 
 * 获取所有产品行情信息
 * 获取单个产品行情信息
 * 获取指数行情
 * 获取产品深度
 * 获取所有交易产品K线数据
 * 获取交易产品历史K线数据
 * 获取指数K线数据
 * 获取标记价格K线数据
 * 获取交易产品公共成交量
 * 获取平台24小时总成交量
 * 
 * 
 * https://www.okx.com/docs-v5/zh/?java#rest-api-market-data
 * 20220421
 * 20210824
 * </pre>
 * 
 * @author lijianqiang
 *
 */
public class OkxMarketDataApi {

    private static final String MARKET_LIST_TICKER = "/api/v5/market/tickers";

    private static final String MARKET_GET_TICKER = "/api/v5/market/ticker";

    private static final String MARKET_CANDLES = "/api/v5/market/candles";

    private static final TypeReference<OkxResponse<List<OkxMarketTicker>>> TYPE_TICKERS = new TypeReference<OkxResponse<List<OkxMarketTicker>>>() {
    };

    /**
     * <pre>
     * 获取所有产品行情信息
     * 
     * 参数名  类型  是否必须    描述
     * instType    String  是   产品类型
     *                          SPOT：币币
     *                          SWAP：永续合约
     *                          FUTURES：交割合约
     *                          OPTION：期权
     * uly String  否   合约标的指数，仅适用于交割/永续/期权 ，如 BTC-USD
     * </pre>
     * 
     * @return
     */
    public static List<OkxMarketTicker> listTicker(String instType, String uly) {
        Objects.requireNonNull(instType, "instType");

        MapCreator holder = MapCreator.create().put("instType", instType).put("uly", uly);
        String result = OkxApiHttpClient.get(OkxConstants.HOST_REST + MARKET_LIST_TICKER, holder.toMap());
        OkxResponse<List<OkxMarketTicker>> response = JacksonUtils.fromJson(result, TYPE_TICKERS);

        return OkxResponseUtils.getData(response);
    }

    /**
     * <pre>
     * 获取单个产品行情信息
     * 
     * 参数名  类型  是否必须    描述
     * instId  String  是   产品ID，如 BTC-USD-SWAP
     * </pre>
     * 
     * @return
     */
    public static OkxMarketTicker getTicker(String instId) {
        Objects.requireNonNull(instId, "instId");

        MapCreator holder = MapCreator.create().put("instId", instId);
        String result = OkxApiHttpClient.get(OkxConstants.HOST_REST + MARKET_GET_TICKER, holder.toMap());

        OkxResponse<List<OkxMarketTicker>> response = JacksonUtils.fromJson(result, TYPE_TICKERS);

        List<OkxMarketTicker> list = OkxResponseUtils.getData(response);
        if (CollectionUtils.isEmpty(list)) {
            return null;
        }
        return list.get(0);

    }

    /**
     * <pre>
     * 获取所有交易产品K线数据
     * 获取K线数据。K线数据按请求的粒度分组返回，K线数据每个粒度最多可获取最近1440条。
     * 请求参数
     * 参数名 类型  是否必须    描述
     * instId  String  是   产品ID，如BTC-USD-190927-5000-C
     * after   String  否   请求此时间戳之前（更旧的数据）的分页内容，传的值为对应接口的ts
     * before  String  否   请求此时间戳之后（更新的数据）的分页内容，传的值为对应接口的ts
     * bar String  否   时间粒度，默认值1m 如 [1m/3m/5m/15m/30m/1H/2H/4H/6H/12H/1D/1W/1M/3M/6M/1Y]
     * limit   String  否   分页返回的结果集数量，最大为100，不填默认返回100条
     * 
     * LJQ：返回的数据按时间降序
     * </pre>
     * 
     * @return
     */
    public static List<OkxMarketKline> listKline(String instId, Long after, Long before, String bar, Integer limit) {
        Objects.requireNonNull(instId, "instId");

        MapCreator holder = MapCreator.create().put("instId", instId).put("after", after).put("before", before)
                .put("bar", bar).put("limit", limit);
        String result = OkxApiHttpClient.get(OkxConstants.HOST_REST + MARKET_CANDLES, holder.toMap());
        JsonNode jn = JacksonUtils.readTree(result);
        return OkxMarketKline.list(jn.get("data"));
    }

    /**
     * <pre>
     * 获取交易产品历史K线数据（仅主流币）
     * 获取最近几年的历史k线数据
     * 
     * 交割、永续：目前暂提供18个underlying的历史k线：
     * BTC-USDT、ETH-USDT、LTC-USDT、ETC-USDT、XRP-USDT、EOS-USDT、BCH-USDT、BSV-USDT、TRX-USDT
     * BTC-USD、ETH-USD、LTC-USD、ETC-USD、XRP-USD、EOS-USD、BCH-USD、BSV-USD、TRX-USD
     * 
     * 目前暂提供10大币对的历史k线：
     * OKB-USDT、BTC-USDT、ETH-USDT、LTC-USDT、ETC-USDT、XRP-USDT、EOS-USDT、BCH-USDT、BSV-USDT、TRX-USDT
     * 
     * 请求参数
     * 参数名 类型  是否必须    描述
     * instId   String  是   产品ID，如BTC-USD-200927
     * after   String  否   请求此时间戳之前（更旧的数据）的分页内容，传的值为对应接口的ts
     * before  String  否   请求此时间戳之后（更新的数据）的分页内容，传的值为对应接口的ts
     * bar String  否   时间粒度，默认值1m 如 [1m/3m/5m/15m/30m/1H/2H/4H/6H/12H/1D/1W/1M/3M/6M/1Y]
     * limit   String  否   分页返回的结果集数量，最大为100，不填默认返回100条
     * 
     * LJQ：返回的数据按时间降序
     * </pre>
     * 
     * @return
     */
    public static List<OkxMarketKline> listKlineHistory(String instId, Long after, Long before, String bar,
            Integer limit) {
        Objects.requireNonNull(instId, "instId");

        MapCreator holder = MapCreator.create().put("instId", instId).put("after", after).put("before", before)
                .put("bar", bar).put("limit", limit);
        String result = OkxApiHttpClient.get(OkxConstants.HOST_REST + MARKET_CANDLES, holder.toMap());
        JsonNode jn = JacksonUtils.readTree(result);
        return OkxMarketKline.list(jn.get("data"));
    }
}
