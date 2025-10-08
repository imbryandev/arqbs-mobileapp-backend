package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActivityOrder {
    public Long activityId;
    public String activityDesc;
    public Long dependencyId;
    public String timeResponsible;
    public String mobileIntegrate;
    public Long activityGroupId;
    public String clientContactable;
}
