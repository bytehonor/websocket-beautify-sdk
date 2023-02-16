package com.bytehonor.sdk.beautify.websocket.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WssListenerHelper {

    private static final Logger LOG = LoggerFactory.getLogger(WssListenerHelper.class);

    public static void onOpen(WssListener listener) {
        try {
            if (listener != null) {
                listener.onOpen();
            }
        } catch (Exception e) {
            LOG.error("onOpen", e);
        }
    }

    public static void onMessage(WssListener listener, String text) {
        try {
            if (listener != null) {
                listener.onMessage(text);
            }
        } catch (Exception e) {
            LOG.error("onOpen", e);
        }

    }

    public static void onClosed(WssListener listener) {
        try {
            if (listener != null) {
                listener.onClosed();
            }
        } catch (Exception e) {
            LOG.error("onClosed", e);
        }
    }

    public static void onFailure(WssListener listener, Throwable error) {
        try {
            if (listener != null) {
                listener.onFailure(error);
            }
        } catch (Exception e) {
            LOG.error("onFailure", e);
        }
    }

}
