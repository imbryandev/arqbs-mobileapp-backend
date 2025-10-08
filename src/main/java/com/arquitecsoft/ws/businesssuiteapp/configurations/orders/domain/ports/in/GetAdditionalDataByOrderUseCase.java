package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.in;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.AdditionalDataOrder;

import java.util.List;

public interface GetAdditionalDataByOrderUseCase {
    List<AdditionalDataOrder> getAdditionalDataByOrder() throws Exception;
}
