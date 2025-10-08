package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.in;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.SerialItem;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request.GetItemsByAttentionTechnicianRequest;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request.GetSerialsByItemWarehouseTechnicianRequest;

import java.util.List;

public interface GetSerialsByItemWarehouseTechnicianUseCase {
    List<SerialItem> getSerialsByItemWarehouseTechnician(GetSerialsByItemWarehouseTechnicianRequest request) throws Exception;
}
