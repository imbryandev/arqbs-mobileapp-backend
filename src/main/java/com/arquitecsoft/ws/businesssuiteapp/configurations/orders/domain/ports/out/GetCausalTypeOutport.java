package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.CausalType;

import java.util.List;

public interface GetCausalTypeOutport {
    List<CausalType> getCausalTypes() throws Exception;
}
