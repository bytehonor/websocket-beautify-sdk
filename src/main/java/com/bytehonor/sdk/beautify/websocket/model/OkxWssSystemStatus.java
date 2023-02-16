package com.bytehonor.sdk.beautify.websocket.model;

import java.io.Serializable;

import com.bytehonor.sdk.lang.spring.util.JacksonUtils;
import com.fasterxml.jackson.databind.JsonNode;

public class OkxWssSystemStatus implements Serializable {

    private static final long serialVersionUID = -227635514471647645L;

    /**
     * 系统维护说明的标题
     */
    private String title;
    /**
     * 系统维护的状态，scheduled：等待中 ; ongoing：进行中 ; completed：已完成 ; canceled：已取消
     */
    private String state;
    /**
     * 系统维护的开始时间,Unix时间戳的毫秒数格式 如：1617788463867
     */
    private String begin;
    /**
     * 系统维护的结束时间,Unix时间戳的毫秒数格式 如：1617788463867
     */
    private String end;
    /**
     * 系统维护详情的超级链接,若无返回值，默认值为空，如：“”
     */
    private String href;
    /**
     * 服务类型， 0：WebSocket ; 1：币币 ; 2：交割 ; 3：永续 ; 4：期权 5：交易服务
     */
    private String serviceType;
    /**
     * 系统，classic：经典账户， unified：统一账户
     */
    private String system;
    /**
     * 改期进度说明，如： 由 2021-01-26T16:30:00.000Z 改期到 2021-01-28T16:30:00.000Z
     */
    private String scheDesc;
    /**
     * 推送时间，Unix时间戳的毫秒数格式，如：1617788463867
     */
    private String ts;

    public static OkxWssSystemStatus of(JsonNode jn) {
        OkxWssSystemStatus item = new OkxWssSystemStatus();
        item.setTitle(JacksonUtils.get(jn, "title"));
        item.setState(JacksonUtils.get(jn, "state"));
        item.setBegin(JacksonUtils.get(jn, "begin"));
        item.setEnd(JacksonUtils.get(jn, "end"));
        item.setHref(JacksonUtils.get(jn, "href"));
        item.setServiceType(JacksonUtils.get(jn, "serviceType"));
        item.setSystem(JacksonUtils.get(jn, "system"));
        item.setScheDesc(JacksonUtils.get(jn, "scheDesc"));
        item.setTs(JacksonUtils.get(jn, "ts"));
        return item;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getBegin() {
        return begin;
    }

    public void setBegin(String begin) {
        this.begin = begin;
    }

    public String getEnd() {
        return end;
    }

    public void setEnd(String end) {
        this.end = end;
    }

    public String getHref() {
        return href;
    }

    public void setHref(String href) {
        this.href = href;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getSystem() {
        return system;
    }

    public void setSystem(String system) {
        this.system = system;
    }

    public String getScheDesc() {
        return scheDesc;
    }

    public void setScheDesc(String scheDesc) {
        this.scheDesc = scheDesc;
    }

    public String getTs() {
        return ts;
    }

    public void setTs(String ts) {
        this.ts = ts;
    }

}
