package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.in;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.ActivityItem;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request.GetItemsByActivityRequest;

import java.util.List;

public interface GetItemsByActivityUseCase {
    List<ActivityItem> getItemsByActivity(GetItemsByActivityRequest request) throws Exception;
}
