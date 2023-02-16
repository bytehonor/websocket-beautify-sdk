package com.bytehonor.sdk.beautify.websocket.model;

import java.io.Serializable;
import java.util.Objects;

//@JsonInclude(JsonInclude.Include.NON_NULL)
public class OkxWssSubscribeArg implements Serializable {

    private static final long serialVersionUID = -2421428432192662002L;

    private String channel;

    private String instId;

    private String instType;

    private String uly;

    public static OkxWssSubscribeArg of(String channel) {
        Objects.requireNonNull(channel, "channel");
        return of(channel, null, null, null);
    }

    public static OkxWssSubscribeArg of(String channel, String instType, String instId, String uly) {
        Objects.requireNonNull(channel, "channel");
        OkxWssSubscribeArg model = new OkxWssSubscribeArg();
        model.setChannel(channel);
        model.setInstId(instId);
        model.setInstType(instType);
        model.setUly(uly);
        return model;
    }

    public static OkxWssSubscribeArg ofInstId(String channel, String instId) {
        Objects.requireNonNull(channel, "channel");
        Objects.requireNonNull(instId, "instId");
        OkxWssSubscribeArg model = new OkxWssSubscribeArg();
        model.setChannel(channel);
        model.setInstId(instId);
        return model;
    }

    public static OkxWssSubscribeArg ofInstType(String channel, String instType) {
        Objects.requireNonNull(channel, "channel");
        Objects.requireNonNull(instType, "instType");
        OkxWssSubscribeArg model = new OkxWssSubscribeArg();
        model.setChannel(channel);
        model.setInstType(instType);
        return model;
    }

    public OkxWssSubscribeArg() {
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getInstId() {
        return instId;
    }

    public void setInstId(String instId) {
        this.instId = instId;
    }

    public String getInstType() {
        return instType;
    }

    public void setInstType(String instType) {
        this.instType = instType;
    }

    public String getUly() {
        return uly;
    }

    public void setUly(String uly) {
        this.uly = uly;
    }

}
