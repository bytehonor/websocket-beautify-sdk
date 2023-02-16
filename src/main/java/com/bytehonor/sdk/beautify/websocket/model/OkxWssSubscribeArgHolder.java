package com.bytehonor.sdk.beautify.websocket.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.util.CollectionUtils;

public class OkxWssSubscribeArgHolder {

    private List<OkxWssSubscribeArg> list;

    public OkxWssSubscribeArgHolder() {
        this.list = Collections.synchronizedList(new ArrayList<OkxWssSubscribeArg>());
    }

    public List<OkxWssSubscribeArg> getList() {
        return list;
    }

    public void setList(List<OkxWssSubscribeArg> list) {
        this.list = list;
    }

    public void add(OkxWssSubscribeArg arg) {
        if (arg == null) {
            return;
        }
        this.list.add(arg);
    }

    public void adds(List<OkxWssSubscribeArg> args) {
        if (CollectionUtils.isEmpty(args)) {
            return;
        }
        this.list.addAll(args);
    }

    public void removeAll() {
        list.clear();
    }

    public int size() {
        return list.size();
    }

}
