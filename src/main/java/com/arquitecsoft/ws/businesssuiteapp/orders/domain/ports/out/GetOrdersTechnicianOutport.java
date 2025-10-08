package com.arquitecsoft.ws.businesssuiteapp.orders.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.Order;

import java.util.List;

public interface GetOrdersTechnicianOutport {
    List<Order> getOrdersTechnician(String technicianId) throws Exception;
}
