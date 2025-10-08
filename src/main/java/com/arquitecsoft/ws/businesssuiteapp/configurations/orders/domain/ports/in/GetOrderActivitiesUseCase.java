package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.in;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.ActivityOrder;

import java.util.List;

public interface GetOrderActivitiesUseCase {
    List<ActivityOrder> getOrderActivities() throws Exception;
}
