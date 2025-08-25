package com.bytehonor.sdk.beautify.websocket.client;

import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.TimeUnit;

import okhttp3.ConnectionPool;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;
import okhttp3.Request;

/**
 * @author lijianqiang
 *
 */
public class OkHttpClientBuilder {

    private static final int MAX_IDLE = 10;

    private static final int CONNECT_POOL_MAX_TOTAL = 1024;

    private static final int CONNECT_POOL_MAX_PER_ROUTE = 1024;

    public static OkHttpClient client() {
        ConnectionPool pool = new ConnectionPool(MAX_IDLE, 3L, TimeUnit.MINUTES);
        Dispatcher dispatcher = new Dispatcher();
        dispatcher.setMaxRequests(CONNECT_POOL_MAX_TOTAL);
        dispatcher.setMaxRequestsPerHost(CONNECT_POOL_MAX_PER_ROUTE);
        return new OkHttpClient.Builder().dispatcher(dispatcher).connectionPool(pool)
                .connectTimeout(6L, TimeUnit.SECONDS).readTimeout(5L, TimeUnit.SECONDS)
                .writeTimeout(5L, TimeUnit.SECONDS).build();
    }
    
    private static Request.Builder builder(Map<String, String> headers) {
        Request.Builder builder = new Request.Builder();
        if (headers != null && headers.isEmpty() == false) {
            for (Entry<String, String> item : headers.entrySet()) {
                builder.header(item.getKey(), item.getValue());
            }
        }
        return builder;
    }
    
    public static Request request(String url, Map<String, String> headers) {
        Request.Builder builder = builder(headers);
        return builder.url(url).build();
    }
}
