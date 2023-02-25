package com.bytehonor.sdk.beautify.websocket.handler;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.beautify.websocket.model.WssMessage;
import com.bytehonor.sdk.lang.spring.string.SpringString;
import com.bytehonor.sdk.lang.spring.thread.LinkedBlockingThread;
import com.bytehonor.sdk.lang.spring.thread.QueueConsumer;

/**
 * @author lijianqiang
 *
 */
public abstract class AbstractWssHandler implements WssHandler {

    private static final Logger LOG = LoggerFactory.getLogger(AbstractWssHandler.class);

    private static final AtomicLong AL = new AtomicLong(0);

    private final LinkedBlockingThread<WssMessage> thread;

    public AbstractWssHandler() {
        this.thread = LinkedBlockingThread.create(new QueueConsumer<WssMessage>() {

            @Override
            public void consume(WssMessage payload) {
                onProcess(payload);
            }

        }, name(), 20480);

        this.thread.start();
    }

    private String name() {
        String name = getClass().getSimpleName();
        if (SpringString.isEmpty(name)) {
            name = "AbstractWssHandler";
        }
        return new StringBuilder().append(name).append("-").append(AL.incrementAndGet()).toString();
    }

    private void add(WssMessage message) {
        Objects.requireNonNull(message, "message");
        if (SpringString.isEmpty(message.getText())) {
            LOG.warn("channel:{} text empty!", message.getChannel());
            return;
        }

        thread.add(message);
    }

    public abstract void onProcess(WssMessage message);

    @Override
    public final void onMessage(String channel, String text) {
        LOG.debug("onMessage channel:{}, text:{}", channel, text);
        add(WssMessage.of(channel, text));
    }
}
