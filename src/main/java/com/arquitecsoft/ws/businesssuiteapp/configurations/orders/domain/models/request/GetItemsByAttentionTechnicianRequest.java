package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetItemsByAttentionTechnicianRequest {
    private String technicianId;
    private String attentionId;
}
