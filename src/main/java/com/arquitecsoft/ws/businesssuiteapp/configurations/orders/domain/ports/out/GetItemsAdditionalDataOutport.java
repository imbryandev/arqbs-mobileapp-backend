package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.AdditionalDataItem;

import java.util.List;

public interface GetItemsAdditionalDataOutport {
    List<AdditionalDataItem> getItemsAdditionalData(String query);
}
