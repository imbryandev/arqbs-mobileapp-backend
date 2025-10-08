package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.AdditionalDataActivity;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request.GetAdditionalDataByActivityRequest;

import java.util.List;

public interface GetAdditionalDataByActivityOutport {
    List<AdditionalDataActivity> getAdditionalDataByActivity(String activityId) throws Exception;
}
