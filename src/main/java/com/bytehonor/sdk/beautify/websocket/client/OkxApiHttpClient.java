package com.bytehonor.sdk.beautify.websocket.client;

import java.io.File;
import java.util.Map;
import java.util.Objects;

import com.bytehonor.sdk.beautify.okhttp.client.OkHttpBeautifyClient;
import com.bytehonor.sdk.beautify.websocket.exception.OkxApiSdkException;

public class OkxApiHttpClient {

    /**
     * 不传递参数的get请求。
     * 
     * @param url
     * @return
     * @throws OkxApiSdkException
     */
    public static String get(String url) {
        return get(url, null, null);
    }

    /**
     * 传递参数的get请求。
     * 
     * @param url
     * @param paramsMap
     * @return
     * @throws OkxApiSdkException
     */
    public static String get(String url, Map<String, String> paramsMap) {
        return get(url, paramsMap, null);
    }

    /**
     * 传递参数，且传递请求头的get请求。
     * 
     * @param url
     * @param paramsMap
     * @param headerMap
     * @return
     * @throws OkxApiSdkException
     */
    public static String get(String url, Map<String, String> paramsMap, Map<String, String> headerMap) {
        return OkHttpBeautifyClient.get(url, paramsMap, headerMap);
    }

    /**
     * 传递参数的postForm请求。
     * 
     * @param url
     * @param paramsMap
     * @return
     * @throws OkxApiSdkException
     */
    public static String postForm(String url, Map<String, String> paramsMap) {
        return postForm(url, paramsMap, null);
    }

    /**
     * 传递参数，且传递请求头的postForm请求。
     * 
     * @param url
     * @param paramsMap
     * @param headerMap
     * @return
     * @throws OkxApiSdkException
     */
    public static String postForm(String url, Map<String, String> paramsMap, Map<String, String> headerMap) {
        return OkHttpBeautifyClient.postForm(url, paramsMap, headerMap);
    }

    /**
     * @param url
     * @param json
     * @return
     */
    public static String postJson(String url, String json) {
        return OkHttpBeautifyClient.postJson(url, json);
    }

    public static String upload(String url, Map<String, String> paramsMap, File file) {
        Objects.requireNonNull(url, "url");
        return OkHttpBeautifyClient.uploadMedia(url, paramsMap, file);
    }

}
