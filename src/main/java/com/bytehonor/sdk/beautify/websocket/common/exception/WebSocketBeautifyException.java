package com.bytehonor.sdk.beautify.websocket.common.exception;

/**
 * WebSocket SDK 统一异常。
 *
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

    public WebSocketBeautifyException(Throwable cause) {
        super(cause);
    }

    public WebSocketBeautifyException(String message, Throwable cause) {
        super(message, cause);
    }
}
