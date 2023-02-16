package com.bytehonor.sdk.beautify.websocket.exception;

/**
 * @author lijianqiang
 *
 */
public class OkxApiSdkException extends RuntimeException {

    private static final long serialVersionUID = -4424438025889240187L;

    public OkxApiSdkException() {
        super();
    }

    public OkxApiSdkException(String message) {
        super(message);
    }

    public OkxApiSdkException(Exception cause) {
        super(cause);
    }
}
