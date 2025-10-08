package com.arquitecsoft.ws.businesssuiteapp.orders.domain.ports.in;

import com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.Order;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.request.GetOrdersTechnicianRequest;

import java.util.List;

public interface GetOrdersTechnicianUseCase {
    List<Order> getOrdersTechnician(GetOrdersTechnicianRequest request) throws Exception;
}
