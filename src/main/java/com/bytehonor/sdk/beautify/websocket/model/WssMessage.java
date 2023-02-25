package com.bytehonor.sdk.beautify.websocket.model;

import java.io.Serializable;

public class WssMessage implements Serializable {

    private static final long serialVersionUID = -2054523646084372103L;

    private String channel;

    private String text;

    public static WssMessage of(String channel, String text) {
        WssMessage model = new WssMessage();
        model.setChannel(channel);
        model.setText(text);
        return model;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

}
