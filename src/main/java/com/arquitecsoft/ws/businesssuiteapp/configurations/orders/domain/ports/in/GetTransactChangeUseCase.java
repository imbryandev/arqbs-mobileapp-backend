package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.in;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.TransactChange;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request.GetTransactChangeRequest;

import java.util.List;

public interface GetTransactChangeUseCase {
    List<TransactChange> getTransactChange(GetTransactChangeRequest request) throws Exception;
}
