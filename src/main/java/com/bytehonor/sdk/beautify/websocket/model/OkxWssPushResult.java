package com.bytehonor.sdk.beautify.websocket.model;

import com.fasterxml.jackson.databind.JsonNode;

public class OkxWssPushResult {

    private OkxWssSubscribeArg arg;

    private JsonNode data;
    
    public static OkxWssPushResult of(OkxWssSubscribeArg arg, JsonNode data) {
        OkxWssPushResult result = new OkxWssPushResult();
        result.setArg(arg);
        result.setData(data);
        return result;
    }

    public OkxWssSubscribeArg getArg() {
        return arg;
    }

    public void setArg(OkxWssSubscribeArg arg) {
        this.arg = arg;
    }

    public JsonNode getData() {
        return data;
    }

    public void setData(JsonNode data) {
        this.data = data;
    }
}
