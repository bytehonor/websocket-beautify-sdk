package com.bytehonor.sdk.beautify.websocket.util;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Map;
import java.util.Map.Entry;

import com.bytehonor.sdk.beautify.websocket.client.OkxApiHttpClient;
import com.bytehonor.sdk.beautify.websocket.constant.OkxConstants;
import com.bytehonor.sdk.beautify.websocket.model.OkxRequest;
import com.bytehonor.sdk.beautify.websocket.model.OkxRequestHeader;
import com.bytehonor.sdk.beautify.websocket.model.OkxSecret;

import java.util.Objects;

public class OkxRequestUtils {

    public static final String G = "/";

    public static String httpGet(OkxRequest request, OkxSecret secret) {
        Objects.requireNonNull(request, "request");
        Objects.requireNonNull(secret, "secret");

        String url = OkxRequestUtils.toUrl(OkxConstants.HOST_REST, request);
        OkxRequestHeader header = OkxSecretUtils.createHeader(request, secret);
        return OkxApiHttpClient.get(url, null, header.toMap());
    }

    public static String toUrl(String host, OkxRequest request) {
        Objects.requireNonNull(host, "host");
        Objects.requireNonNull(request, "holder");
        return toUrl(host, request.requestPath(), request.toGetString());
    }

    private static String toUrl(String host, String requestPath, String params) {
        StringBuilder sb = new StringBuilder(host);
        final boolean starts = requestPath.startsWith(G);
        if (host.endsWith(G)) {
            if (starts) {
                requestPath = requestPath.substring(1, requestPath.length());
            }
            sb.append(requestPath);
        } else {
            if (starts == false) {
                requestPath = G + requestPath;
            }
            sb.append(requestPath);
        }
        if (params != null && params.length() > 1) {
            sb.append("?").append(params);
        }

        return sb.toString();
    }

    /**
     * 没有问号
     * 
     * @param params
     * @return
     */
    public static String toString(Map<String, String> params) {
        if (params == null || params.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Entry<String, String> item : params.entrySet()) {
            sb.append(item.getKey()).append("=").append(item.getValue());
            sb.append("&");
        }
        int length = sb.length();
        return sb.substring(0, length - 1);
    }

    public static String utcTime(LocalDateTime ldt) {
        Objects.requireNonNull(ldt, "ldt");
        return ldt.toInstant(ZoneOffset.of("+8")).toString();
    }
}
