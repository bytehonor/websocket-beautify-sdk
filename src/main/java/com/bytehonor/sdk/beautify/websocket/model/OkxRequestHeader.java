package com.bytehonor.sdk.beautify.websocket.model;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.beautify.websocket.constant.OkxConstants;

public class OkxRequestHeader {

    private static Logger LOG = LoggerFactory.getLogger(OkxRequestHeader.class);

    private String key;

    private String sign;

    private String timestamp;

    private String passphrase;

    public Map<String, String> toMap() {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(sign, "sign");
        Objects.requireNonNull(timestamp, "timestamp");
        Objects.requireNonNull(passphrase, "passphrase");

        Map<String, String> map = new HashMap<String, String>();
        map.put(OkxConstants.OK_ACCESS_KEY, key);
        map.put(OkxConstants.OK_ACCESS_SIGN, sign);
        map.put(OkxConstants.OK_ACCESS_TIMESTAMP, timestamp);
        map.put(OkxConstants.OK_ACCESS_PASSPHRASE, passphrase);

        if (LOG.isDebugEnabled()) {
            for (Entry<String, String> item : map.entrySet()) {
                LOG.debug("{}:{}", item.getKey(), item.getValue());
            }
        }

        return map;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getSign() {
        return sign;
    }

    public void setSign(String sign) {
        this.sign = sign;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public String getPassphrase() {
        return passphrase;
    }

    public void setPassphrase(String passphrase) {
        this.passphrase = passphrase;
    }

}
