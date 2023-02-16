package com.bytehonor.sdk.beautify.websocket.constant;

public class OkxConstants {

    public static final String GET = "GET";

    public static final String POST = "POST";

    public static final String HOST_REST = "https://www.okx.com";

    public static final String WEB_SOCKET_PUBLIC = "wss://ws.okx.com:8443/ws/v5/public";

    public static final String WEB_SOCKET_PRIVATE = "wss://ws.okx.com:8443/ws/v5/private";

    /**
     * 字符串类型的APIKey
     */
    public static final String OK_ACCESS_KEY = "OK-ACCESS-KEY";

    /**
     * 使用HMAC SHA256哈希函数获得哈希值，再使用Base-64编码
     */
    public static final String OK_ACCESS_SIGN = "OK-ACCESS-SIGN";

    /**
     * 发起请求的时间（UTC），如：2020-12-08T09:08:57.715Z
     */
    public static final String OK_ACCESS_TIMESTAMP = "OK-ACCESS-TIMESTAMP";

    /**
     * 您在创建API密钥时指定的Passphrase。
     */
    public static final String OK_ACCESS_PASSPHRASE = "OK-ACCESS-PASSPHRASE";

}
