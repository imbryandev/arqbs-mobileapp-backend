package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.in;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.WarehouseItem;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request.GetWarehousesByActivityRequest;

import java.util.List;

public interface GetWarehousesByActivityUseCase {
    List<WarehouseItem> getWarehousesByActivity(GetWarehousesByActivityRequest request) throws Exception;
}
