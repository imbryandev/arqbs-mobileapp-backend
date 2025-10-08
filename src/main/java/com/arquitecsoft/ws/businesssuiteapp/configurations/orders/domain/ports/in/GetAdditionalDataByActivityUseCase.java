package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.in;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.AdditionalDataActivity;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request.GetAdditionalDataByActivityRequest;

import java.util.List;

public interface GetAdditionalDataByActivityUseCase {
    List<AdditionalDataActivity> getAdditionalDataByActivity(GetAdditionalDataByActivityRequest request) throws Exception;
}
