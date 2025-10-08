package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.ActivityItem;

import java.util.List;

public interface GetAdditionalItemsByActivityOutport {
    List<ActivityItem> getAdditionalItemsByActivity(String activityId) throws Exception;
}
