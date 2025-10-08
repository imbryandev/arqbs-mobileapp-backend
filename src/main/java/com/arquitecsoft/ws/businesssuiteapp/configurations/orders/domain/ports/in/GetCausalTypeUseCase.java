package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.in;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.CausalType;

import java.util.List;

public interface GetCausalTypeUseCase {

    List<CausalType> getCausalType() throws Exception;
}
