package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models;

import lombok.Data;

@Data
public class CausalActivity {
    public long causalActivityId;
    public String description;
    public String causalType;
    public long activityId;
    public String additionalData;
}
