package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.SerialItem;

import java.util.List;

public interface GetSerialsByItemWarehouseTechnicianAttentionOutport {
    List<SerialItem> getSerialsByItemWarehouseTechnicianAttention(String itemId, String warehouseId, String technicianId, String attentionId) throws Exception;
}
