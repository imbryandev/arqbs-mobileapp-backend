package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.ActivityItem;

import java.util.List;

public interface GetItemsByActivityOutport {
    List<ActivityItem> getItemsByActivity(String activityId) throws Exception;
}
