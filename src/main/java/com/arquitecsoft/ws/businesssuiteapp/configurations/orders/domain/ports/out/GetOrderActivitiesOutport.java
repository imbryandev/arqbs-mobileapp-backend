package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.ActivityOrder;

import java.util.List;

public interface GetOrderActivitiesOutport {
    List<ActivityOrder> getOrderActivities() throws Exception;
}
