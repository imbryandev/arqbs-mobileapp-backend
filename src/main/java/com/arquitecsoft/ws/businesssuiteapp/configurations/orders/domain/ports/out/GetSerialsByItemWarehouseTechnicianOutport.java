package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.SerialItem;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request.GetItemsByAttentionTechnicianRequest;

import java.util.List;

public interface GetSerialsByItemWarehouseTechnicianOutport {
    List<SerialItem> getSerialsByItemWarehouseTechnician(String itemId, String warehouseId, String technicianId) throws Exception;
}
