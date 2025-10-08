package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models;

import lombok.Data;

@Data
public class AdditionalDataOrder {
    private int additionalDataOrderId;
    private int group;
    private String description;
    private String legaType;
    private int causalActivityId;
    private String activityDescription;
    private String flgActive;
    private String additionalDataDescription;
    private String mandatory;
    private int order;
    private String orderId;
    private String value;
    private long quantity;
    public String dataType;
    public String lov;
}
