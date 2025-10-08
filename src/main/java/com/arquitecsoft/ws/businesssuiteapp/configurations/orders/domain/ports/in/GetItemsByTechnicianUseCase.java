package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.in;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.ActivityItem;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request.GetItemsByTechnicianRequest;

import java.util.List;

public interface GetItemsByTechnicianUseCase {
    List<ActivityItem> getItemsByTechnician(GetItemsByTechnicianRequest request) throws Exception;
}
