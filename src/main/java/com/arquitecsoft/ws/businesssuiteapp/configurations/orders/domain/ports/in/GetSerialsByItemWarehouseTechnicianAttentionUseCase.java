package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.in;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.SerialItem;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request.GetSerialsByItemWarehouseTechnicianAttentionRequest;

import java.util.List;

public interface GetSerialsByItemWarehouseTechnicianAttentionUseCase {
    List<SerialItem> getSerialsByItemWarehouseTechnicianAttention(GetSerialsByItemWarehouseTechnicianAttentionRequest request) throws Exception;
}
