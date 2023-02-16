package com.bytehonor.sdk.beautify.websocket.model;

import java.util.List;

import com.bytehonor.sdk.lang.spring.util.JacksonUtils;


public class OkxWssOperation {

    private String op;

    private List<OkxWssSubscribeArg> args;

    public static OkxWssOperation of(String op, List<OkxWssSubscribeArg> args) {
        OkxWssOperation model = new OkxWssOperation();
        model.setOp(op);
        model.setArgs(args);
        return model;
    }

    @Override
    public String toString() {
        return toJson();
    }

    public String toJson() {
        return JacksonUtils.toJson(this);
    }

    public String getOp() {
        return op;
    }

    public void setOp(String op) {
        this.op = op;
    }

    public List<OkxWssSubscribeArg> getArgs() {
        return args;
    }

    public void setArgs(List<OkxWssSubscribeArg> args) {
        this.args = args;
    }

}
