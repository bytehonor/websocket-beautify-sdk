package com.bytehonor.sdk.beautify.websocket.exception;

/**
 * @author lijianqiang
 *
 */
public class WebSocketBeautifyException extends RuntimeException {

    private static final long serialVersionUID = -4363592855146433554L;

    public WebSocketBeautifyException() {
        super();
    }

    public WebSocketBeautifyException(String message) {
        super(message);
    }

    public WebSocketBeautifyException(Exception cause) {
        super(cause);
    }
}
