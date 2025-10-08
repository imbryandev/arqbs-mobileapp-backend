package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.ActivityItem;

import java.util.List;

public interface GetItemsByAttentionTechnicianOutport {
    List<ActivityItem> getItemsByAttentionTechnician(String technicianId, String attentionId) throws Exception;
}
