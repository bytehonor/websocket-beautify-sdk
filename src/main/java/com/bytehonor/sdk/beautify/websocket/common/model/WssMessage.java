package com.bytehonor.sdk.beautify.websocket.common.model;

import java.io.Serializable;

public class WssMessage implements Serializable {

    private static final long serialVersionUID = -2054523646084372103L;

    private String stamp;

    private String text;

    public static WssMessage of(String stamp, String text) {
        WssMessage model = new WssMessage();
        model.setStamp(stamp);
        model.setText(text);
        return model;
    }

    public String getStamp() {
        return stamp;
    }

    public void setStamp(String stamp) {
        this.stamp = stamp;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

}
