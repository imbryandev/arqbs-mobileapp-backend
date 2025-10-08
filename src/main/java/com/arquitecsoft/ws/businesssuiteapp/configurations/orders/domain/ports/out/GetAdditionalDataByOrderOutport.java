package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.AdditionalDataOrder;

import java.util.List;

public interface GetAdditionalDataByOrderOutport {
    List<AdditionalDataOrder> getAdditionalDataByOrder() throws Exception;
}
