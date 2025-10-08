package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.in;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.AdditionalDataItem;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request.GetItemsAdditionalDataRequest;

import java.util.List;

public interface GetItemsAdditionalDataUseCase {
    List<AdditionalDataItem> getItemsAdditionalData(GetItemsAdditionalDataRequest request) throws Exception;
}
