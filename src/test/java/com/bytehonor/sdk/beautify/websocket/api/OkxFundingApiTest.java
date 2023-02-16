package com.bytehonor.sdk.beautify.websocket.api;

import static org.junit.Assert.assertTrue;

import java.util.List;

import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.beautify.websocket.model.OkxAssertBalance;
import com.bytehonor.sdk.beautify.websocket.model.OkxAssertBalanceRequest;
import com.bytehonor.sdk.beautify.websocket.model.OkxAssertCurrency;
import com.bytehonor.sdk.beautify.websocket.model.OkxAssertDepositAddress;
import com.bytehonor.sdk.beautify.websocket.model.OkxAssertDepositAddressRequest;
import com.bytehonor.sdk.beautify.websocket.model.OkxAssertDepositHistory;
import com.bytehonor.sdk.beautify.websocket.model.OkxAssertDepositHistoryRequest;
import com.bytehonor.sdk.beautify.websocket.model.OkxSecret;

public class OkxFundingApiTest {

    private static Logger LOG = LoggerFactory.getLogger(OkxFundingApiTest.class);

    @Test
    public void testListCurrency() {
        OkxSecret secret = OkxSecretTester.create();
        List<OkxAssertCurrency> list = OkxFundingApi.listCurrency(secret);
        for (OkxAssertCurrency item : list) {
            LOG.info("item ccy:{}, chain:{}", item.getCcy(), item.getChain());

        }

        assertTrue("testListCurrency", list.size() > 0);
    }

    @Test
    public void testListBalance() {
        OkxAssertBalanceRequest request = new OkxAssertBalanceRequest();
        request.setCcy("BTC");
        OkxSecret secret = OkxSecretTester.create();
        List<OkxAssertBalance> list = OkxFundingApi.listBalance(request, secret);
        for (OkxAssertBalance item : list) {
            LOG.info("item ccy:{}, availBal:{}", item.getCcy(), item.getAvailBal());

        }

        assertTrue("testListBalance", list.size() > 0);
    }

    @Test
    public void testListDepositAddress() {
        OkxAssertDepositAddressRequest request = new OkxAssertDepositAddressRequest();
        request.setCcy("USDT");
        OkxSecret secret = OkxSecretTester.create();
        List<OkxAssertDepositAddress> list = OkxFundingApi.listDepositAddress(request, secret);
        for (OkxAssertDepositAddress item : list) {
            LOG.info("item ccy:{}, addr:{}", item.getCcy(), item.getAddr());

        }

        assertTrue("testListDepositAddress", list.size() > 0);
    }

    @Test
    public void testListDepositHistory() {
        OkxAssertDepositHistoryRequest request = new OkxAssertDepositHistoryRequest();
        request.setCcy("USDT");
        OkxSecret secret = OkxSecretTester.create();
        List<OkxAssertDepositHistory> list = OkxFundingApi.listDepositHistory(request, secret);
        for (OkxAssertDepositHistory item : list) {
            LOG.info("item ccy:{}, amt:{}", item.getCcy(), item.getAmt());

        }

        assertTrue("testListDepositHistory", list.size() > 0);
    }

}
