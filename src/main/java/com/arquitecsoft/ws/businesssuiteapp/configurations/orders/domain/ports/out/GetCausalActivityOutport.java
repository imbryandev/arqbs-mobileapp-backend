package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.CausalActivity;

import java.util.List;

public interface GetCausalActivityOutport {
    List<CausalActivity> getCausalActivity(String activityId) throws Exception;
}
