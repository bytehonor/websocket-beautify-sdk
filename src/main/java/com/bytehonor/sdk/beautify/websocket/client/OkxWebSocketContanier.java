package com.bytehonor.sdk.beautify.websocket.client;

import java.util.List;
import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.CollectionUtils;

import com.bytehonor.sdk.beautify.websocket.constant.OkxConstants;
import com.bytehonor.sdk.beautify.websocket.listener.DefaultWssListener;
import com.bytehonor.sdk.beautify.websocket.listener.WssListener;
import com.bytehonor.sdk.beautify.websocket.model.OkxWssSubscribeArg;
import com.bytehonor.sdk.beautify.websocket.model.OkxWssSubscribeArgHolder;
import com.bytehonor.sdk.beautify.websocket.task.OkxScheduleTaskExecutor;
import com.bytehonor.sdk.beautify.websocket.task.OkxTaskBuilder;

public final class OkxWebSocketContanier {

    private static final Logger LOG = LoggerFactory.getLogger(OkxWebSocketContanier.class);

    private WebSocketClient client;

    private final OkxWssSubscribeArgHolder holder;

    private OkxWebSocketContanier() {
        this.holder = new OkxWssSubscribeArgHolder();
    }

    /**
     * 延迟加载(线程安全)
     *
     */
    private static class LazyHolder {
        private static OkxWebSocketContanier instance = new OkxWebSocketContanier();
    }

    private static OkxWebSocketContanier getInstance() {
        return LazyHolder.instance;
    }

    public static void connect() {
        connect(new DefaultWssListener());
    }

    /**
     * 有启动ping任务，只能调用一次
     * 
     * @param listener
     */
    public static void connect(WssListener listener) {
        Objects.requireNonNull(listener, "listener");

        LOG.info("connect begin ...");
        if (getInstance().client == null) {
            getInstance().client = new WebSocketClient(OkxConstants.WEB_SOCKET_PUBLIC, listener);
        }

        doConnect();

        OkxScheduleTaskExecutor.scheduleAtFixedRate(OkxTaskBuilder.clientPing(), 20L, 25L);
    }

    private static void doConnect() {
        getInstance().client.connect();
    }

    public static void ping() {
        getInstance().client.send("ping");
    }

    public static void reconnect() {
        LOG.info("reconnect begin ...");

        doConnect();

        for (int i = 0; i < 20; i++) {
            try {
                Thread.sleep(250L);
            } catch (InterruptedException e) {
                LOG.error("sleep", e);
            }
            if (isConnected()) {
                LOG.info("reconnect connected ok, i:{}", i);
                break;
            }
        }
        if (isConnected() == false) {
            LOG.error("reconnect connected failed");
            return;
        }

        LOG.info("reconnect success ...");
        List<OkxWssSubscribeArg> args = getInstance().holder.getList();
        if (CollectionUtils.isEmpty(args)) {
            return;
        }
//        getInstance().client.subscribe(args);
        LOG.info("subscribe again ...");
    }

    /**
     * 订阅，参数为频道组成的集合 Bulk Subscription
     *
     * @param args
     */
    public static void subscribe(List<OkxWssSubscribeArg> args) {
        if (CollectionUtils.isEmpty(args)) {
            return;
        }
        getInstance().holder.adds(args);
//        getInstance().client.subscribe(args);
    }

    public static void unsubscribe(List<OkxWssSubscribeArg> args) {
        if (CollectionUtils.isEmpty(args)) {
            return;
        }
//        getInstance().client.unsubscribe(args);
    }

    public static void unsubscribeAll() {
        List<OkxWssSubscribeArg> args = getInstance().holder.getList();
        if (CollectionUtils.isEmpty(args)) {
            return;
        }
        unsubscribe(args);
        getInstance().holder.removeAll();
    }

    public static boolean isConnected() {
        return getInstance().client.isConnected();
    }

//    public static void addHandler(OkxWssChannelHandler handler) {
//        OkxWssChannelHandlerFactory.add(handler);
//    }
}
