package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.WarehouseItem;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request.GetWarehousesByActivityRequest;

import java.util.List;

public interface GetWarehousesByActivityOutport {
    List<WarehouseItem> getWarehousesByActivity(String activityId) throws Exception;
}
