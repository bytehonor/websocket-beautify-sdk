package com.bytehonor.sdk.beautify.websocket.model;

import java.time.LocalDateTime;
import java.util.Map;

import com.bytehonor.sdk.beautify.websocket.constant.OkxConstants;
import com.bytehonor.sdk.beautify.websocket.util.OkxRequestUtils;

public abstract class OkxRequest {

    protected String timestamp;

    public abstract String method();

    public abstract String requestPath();

    public abstract Map<String, String> toParamsMap();

    public abstract String toGetString();

    public abstract String toPostJson();

    public OkxRequest() {
        this.timestamp = OkxRequestUtils.utcTime(LocalDateTime.now());
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public String toData() {
        StringBuilder sb = new StringBuilder();
        sb.append(timestamp).append(method()).append(requestPath());
        if (OkxConstants.GET.equals(method())) {
            String src = toGetString();
            if (src != null && src.length() > 1 && requestPath().endsWith("?") == false) {
                sb.append("?");
            }
            sb.append(src);
        } else {
            sb.append(toPostJson());
        }
        return sb.toString();
    }

}
