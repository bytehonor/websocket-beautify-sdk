package com.bytehonor.sdk.beautify.websocket.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import com.bytehonor.sdk.beautify.websocket.constant.OkxWssPublicChannelEnum;
import com.bytehonor.sdk.beautify.websocket.model.OkxWssSubscribeArg;

public class OkxWssPublicChannelUtils {

    /**
     * <pre>
     * 产品频道
     * 
     * 首次订阅推送产品的全量数据；后续当有产品状态变化时（如期货交割、期权行权、新合约/币对上线、人工暂停/恢复交易等），推送产品的增量数据。
     * 
     * https://www.okex.com/docs-v5/zh/#websocket-api-public-channel-instruments-channel
     * 
     * </pre>
     * 
     * @return
     */
    public static List<OkxWssSubscribeArg> instrumentsAll() {
        List<OkxWssSubscribeArg> args = new ArrayList<OkxWssSubscribeArg>();
        args.add(OkxWssSubscribeArg.ofInstType(OkxWssPublicChannelEnum.INSTRUMENTS.getKey(), "SPOT"));
        args.add(OkxWssSubscribeArg.ofInstType(OkxWssPublicChannelEnum.INSTRUMENTS.getKey(), "SWAP"));
        args.add(OkxWssSubscribeArg.ofInstType(OkxWssPublicChannelEnum.INSTRUMENTS.getKey(), "FUTURES"));
        args.add(OkxWssSubscribeArg.ofInstType(OkxWssPublicChannelEnum.INSTRUMENTS.getKey(), "OPTION"));
        return args;
    }

    public static List<OkxWssSubscribeArg> instrument(String instType) {
        List<OkxWssSubscribeArg> args = new ArrayList<OkxWssSubscribeArg>();
        args.add(OkxWssSubscribeArg.ofInstType(OkxWssPublicChannelEnum.INSTRUMENTS.getKey(), instType));
        return args;
    }

    public static List<OkxWssSubscribeArg> instruments(Set<String> instTypes) {
        List<OkxWssSubscribeArg> args = new ArrayList<OkxWssSubscribeArg>();
        for (String instType : instTypes) {
            args.add(OkxWssSubscribeArg.ofInstType(OkxWssPublicChannelEnum.INSTRUMENTS.getKey(), instType));
        }
        return args;
    }

    /**
     * <pre>
     * 行情频道
     * 
     * 获取产品的最新成交价、买一价、卖一价和24小时交易量等信息，每100ms有数据更新推送一次数据
     * 
     * https://www.okex.com/docs-v5/zh/#websocket-api-public-channel-tickers-channel
     * 
     * </pre>
     * 
     * @return
     */
    public static List<OkxWssSubscribeArg> tickers(String instId) {
        List<OkxWssSubscribeArg> args = new ArrayList<OkxWssSubscribeArg>();
        args.add(OkxWssSubscribeArg.ofInstId(OkxWssPublicChannelEnum.TICKERS.getKey(), instId));
        return args;
    }

    public static List<OkxWssSubscribeArg> tickersBatch(Set<String> instIds) {
        List<OkxWssSubscribeArg> args = new ArrayList<OkxWssSubscribeArg>();
        for (String instId : instIds) {
            args.add(OkxWssSubscribeArg.ofInstId(OkxWssPublicChannelEnum.TICKERS.getKey(), instId));
        }
        return args;
    }

    /**
     * <pre>
     * 持仓总量频道
     * 获取持仓总量，每3s有数据更新推送一次数据
     * </pre>
     * 
     * @param instIds
     * @return
     */
    public static List<OkxWssSubscribeArg> openInterest(Set<String> instIds) {
        List<OkxWssSubscribeArg> args = new ArrayList<OkxWssSubscribeArg>();
        for (String instId : instIds) {
            args.add(OkxWssSubscribeArg.ofInstId(OkxWssPublicChannelEnum.OPEN_INTEREST.getKey(), instId));
        }
        return args;
    }

    /**
     * <pre>
     * 资金费率频道
     * 获取合约资金费率，一分钟推送一次数据
     * </pre>
     * 
     * @param instIds
     * @return
     */
    public static List<OkxWssSubscribeArg> fundingRates(Set<String> instIds) {
        List<OkxWssSubscribeArg> args = new ArrayList<OkxWssSubscribeArg>();
        for (String instId : instIds) {
            args.add(OkxWssSubscribeArg.ofInstId(OkxWssPublicChannelEnum.FUNDING_RATE.getKey(), instId));
        }
        return args;
    }

    /**
     * <pre>
     * 资金费率频道
     * 获取合约资金费率，一分钟推送一次数据
     * </pre>
     * 
     * @param instId
     * @return
     */
    public static List<OkxWssSubscribeArg> fundingRate(String instId) {
        List<OkxWssSubscribeArg> args = new ArrayList<OkxWssSubscribeArg>();
        args.add(OkxWssSubscribeArg.ofInstId(OkxWssPublicChannelEnum.FUNDING_RATE.getKey(), instId));
        return args;
    }

    /**
     * <pre>
     * Status 频道
     * 获取系统维护的状态，当系统维护状态改变时推送。首次订阅：”推送最新一条的变化数据“；后续每次有状态变化，推送变化的内容。
     * </pre>
     * 
     * @return
     */
    public static List<OkxWssSubscribeArg> status() {
        List<OkxWssSubscribeArg> args = new ArrayList<OkxWssSubscribeArg>();
        args.add(OkxWssSubscribeArg.of(OkxWssPublicChannelEnum.STATUS.getKey()));
        return args;
    }

    /**
     * <pre>
     * K线频道
     * 
     * candle1Y
     * candle6M candle3M candle1M
     * candle1W
     * candle1D candle2D candle3D candle5D
     * candle12H candle6H candle4H candle2H candle1H
     * candle30m candle15m candle5m candle3m candle1m
     * </pre>
     * 
     * @return
     */
    public static List<OkxWssSubscribeArg> klines(String instId, Set<String> candles) {
        List<OkxWssSubscribeArg> args = new ArrayList<OkxWssSubscribeArg>();
        for (String candle : candles) {
            args.add(OkxWssSubscribeArg.ofInstId(candle, instId));
        }
        return args;
    }

    /**
     * K线频道
     * 
     * @param instId
     * @param candle
     * @return
     */
    public static List<OkxWssSubscribeArg> kline(String instId, String candle) {
        List<OkxWssSubscribeArg> args = new ArrayList<OkxWssSubscribeArg>();
        args.add(OkxWssSubscribeArg.ofInstId(candle, instId));
        return args;
    }

}
