package com.bytehonor.sdk.beautify.websocket.model;

public class OkxWssEventResult {

    private String event;

    private String code;

    private String msg;

    private OkxWssSubscribeArg arg;

    public static OkxWssEventResult of(String event, String code, String msg, OkxWssSubscribeArg arg) {
        OkxWssEventResult result = new OkxWssEventResult();
        result.setEvent(event);
        result.setCode(code);
        result.setMsg(msg);
        result.setArg(arg);
        return result;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public String getEvent() {
        return event;
    }

    public void setEvent(String event) {
        this.event = event;
    }

    public OkxWssSubscribeArg getArg() {
        return arg;
    }

    public void setArg(OkxWssSubscribeArg arg) {
        this.arg = arg;
    }

}
