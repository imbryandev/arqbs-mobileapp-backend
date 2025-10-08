package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.in;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.ActivityItem;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request.GetAdditionalItemsByActivityRequest;

import java.util.List;

public interface GetAdditionalItemsByActivityUseCase {
    List<ActivityItem> getAdditionalItemsByActivity(GetAdditionalItemsByActivityRequest request) throws Exception;
}
