package com.arquitecsoft.ws.businesssuiteapp.orders.domain.ports.in;

import com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.response.SetOrdersTechnicianResponse;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.request.SetOrdersTechnicianRequest;

public interface SetOrdersTechnicianUseCase {
    SetOrdersTechnicianResponse setOrdersTechnician(SetOrdersTechnicianRequest request) throws Exception;
}
