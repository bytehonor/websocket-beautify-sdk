package com.bytehonor.sdk.beautify.websocket.util;

import java.util.Base64;
import java.util.Objects;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.beautify.websocket.exception.OkxApiSdkException;
import com.bytehonor.sdk.beautify.websocket.model.OkxRequest;
import com.bytehonor.sdk.beautify.websocket.model.OkxRequestHeader;
import com.bytehonor.sdk.beautify.websocket.model.OkxSecret;

public class OkxSecretUtils {

    private static Logger LOG = LoggerFactory.getLogger(OkxSecretUtils.class);

    public static final String HMAC = "HmacSHA256";
    public static final String UTF8 = "UTF-8";
    private static final Base64.Encoder BASE64_ENCODER = Base64.getEncoder();

    public static OkxRequestHeader createHeader(OkxRequest request, OkxSecret secret) {
        OkxRequestHeader header = new OkxRequestHeader();
        header.setTimestamp(request.getTimestamp());
        header.setKey(secret.getApiKey());
        header.setSign(sign(request.toData(), secret.getSecretKey()));
        header.setPassphrase(secret.getPassphrase());
        return header;
    }

    public static String sign(String data, String secretKey) {
        Objects.requireNonNull(data, "data");
        Objects.requireNonNull(secretKey, "secretKey");
        LOG.debug("sign data:{}", data);
        try {
            return HMACSHA256(data, secretKey);
        } catch (Exception e) {
            throw new OkxApiSdkException(e);
        }
    }

    /**
     * 生成 HMACSHA256
     * 
     * @param data 待处理数据
     * @param key  密钥
     * @return 加密结果
     * @throws Exception
     */
    public static String HMACSHA256(String data, String key) {
        Objects.requireNonNull(data, "data");
        Objects.requireNonNull(key, "key");

        try {
            Mac sha256_HMAC = Mac.getInstance(HMAC);
            SecretKeySpec secretKey = new SecretKeySpec(key.getBytes(UTF8), HMAC);
            sha256_HMAC.init(secretKey);
            byte[] bytes = sha256_HMAC.doFinal(data.getBytes(UTF8));
            // 下面是坑爹的地方
            // okex官方说:
            // 使用HMAC SHA256哈希函数获得哈希值，再使用Base-64编码（请参阅签名）。
            // OK-ACCESS-SIGN的请求头是对timestamp + method + requestPath +
            // body字符串（+表示字符串连接），以及SecretKey，使用HMAC SHA256方法加密，通过Base-64编码输出而得到的。
            // 如：sign=CryptoJS.enc.Base64.Stringify(CryptoJS.HmacSHA256(timestamp + 'GET' +
            // '/users/self/verify', SecretKey))

//        StringBuilder sb = new StringBuilder();
//        for (byte item : array) {
//            sb.append(Integer.toHexString((item & 0xFF) | 0x100).substring(1, 3));
//        }
//        return sb.toString();

            // 直接base64
            // https://blog.csdn.net/weixin_37460672/article/details/103236369
            return BASE64_ENCODER.encodeToString(bytes);
        } catch (Exception e) {
            throw new OkxApiSdkException(e);
        }
    }
}
