package com.bytehonor.sdk.beautify.websocket.client;

import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.TimeUnit;

import okhttp3.ConnectionPool;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;
import okhttp3.Request;

/**
 * OkHttpClient 单例持有者。
 * <p>
 * OkHttp 官方建议全局复用同一个 OkHttpClient 以共享连接池与调度器，避免每次建连或重连
 * 都创建新的客户端实例。
 * </p>
 *
 * @author lijianqiang
 *
 */
final class OkHttpClientHolder {

    private static final int MAX_IDLE = 5;

    private static final int MAX_REQUESTS = 1024;

    private static final int MAX_REQUESTS_PER_HOST = 1024;

    private static final OkHttpClient CLIENT = build();

    private OkHttpClientHolder() {
    }

    private static OkHttpClient build() {
        ConnectionPool pool = new ConnectionPool(MAX_IDLE, 3L, TimeUnit.MINUTES);
        Dispatcher dispatcher = new Dispatcher();
        dispatcher.setMaxRequests(MAX_REQUESTS);
        dispatcher.setMaxRequestsPerHost(MAX_REQUESTS_PER_HOST);
        return new OkHttpClient.Builder().dispatcher(dispatcher).connectionPool(pool)
                .connectTimeout(6L, TimeUnit.SECONDS).readTimeout(5L, TimeUnit.SECONDS)
                .writeTimeout(5L, TimeUnit.SECONDS).build();
    }

    static OkHttpClient client() {
        return CLIENT;
    }

    static Request request(String url, Map<String, String> headers) {
        Request.Builder builder = new Request.Builder().url(url);
        if (headers != null && headers.isEmpty() == false) {
            for (Entry<String, String> item : headers.entrySet()) {
                builder.header(item.getKey(), item.getValue());
            }
        }
        return builder.build();
    }
}
