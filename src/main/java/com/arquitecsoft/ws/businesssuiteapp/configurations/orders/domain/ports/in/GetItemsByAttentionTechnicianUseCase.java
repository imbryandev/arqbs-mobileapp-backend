package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.in;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.ActivityItem;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request.GetItemsByAttentionTechnicianRequest;

import java.util.List;

public interface GetItemsByAttentionTechnicianUseCase {
    List<ActivityItem> getItemsByAttentionTechnician(GetItemsByAttentionTechnicianRequest request) throws Exception;
}
