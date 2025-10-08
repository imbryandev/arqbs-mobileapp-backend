package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.in;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.CausalActivity;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request.GetCausalActivityRequest;

import java.util.List;

public interface GetCausalActivityUseCase {
    List<CausalActivity> getCausalActivity(GetCausalActivityRequest request) throws Exception;
}
