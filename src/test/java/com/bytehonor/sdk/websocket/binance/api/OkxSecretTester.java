package com.bytehonor.sdk.websocket.binance.api;

import com.bytehonor.sdk.websocket.binance.model.OkxSecret;

public class OkxSecretTester {

    public static OkxSecret create() {
        OkxSecret secret = new OkxSecret();
        secret.setApiKey("a95aff1f-56a5-46a9-abbe-1191cb0fd9ca");
        secret.setSecretKey("E03666041CA2B8BC45B575016948A6B3");
        secret.setPassphrase("bytehonorv5api202104lijianqiang");
        return secret;
    }
}
