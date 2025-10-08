package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.TransactChange;

import java.util.List;

public interface GetTransactChangeOutport {
    List<TransactChange> getTransactChange(String transactId) throws Exception;
}
