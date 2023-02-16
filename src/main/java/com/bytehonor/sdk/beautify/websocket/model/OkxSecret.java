package com.bytehonor.sdk.beautify.websocket.model;

import java.util.Objects;

public class OkxSecret {

    private String apiKey;

    private String secretKey;

    private String passphrase;

    public OkxSecret(String apiKey, String secretKey, String passphrase) {
        this.apiKey = apiKey;
        this.secretKey = secretKey;
        this.passphrase = passphrase;
    }

    public OkxSecret() {
        this(null, null, null);
    }

    public static OkxSecret create(String apiKey, String secretKey, String passphrase) {
        Objects.requireNonNull(apiKey, "apiKey");
        Objects.requireNonNull(secretKey, "secretKey");
        Objects.requireNonNull(passphrase, "passphrase");
        return new OkxSecret(apiKey, secretKey, passphrase);
    }

    public String getApiKey() {
        return apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

    public String getSecretKey() {
        return secretKey;
    }

    public void setSecretKey(String secretKey) {
        this.secretKey = secretKey;
    }

    public String getPassphrase() {
        return passphrase;
    }

    public void setPassphrase(String passphrase) {
        this.passphrase = passphrase;
    }

}
