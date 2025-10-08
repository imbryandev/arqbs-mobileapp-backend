package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdditionalDataItem {
    public String additionalDataItemId;
    public String additionalDataItemDesc;
    public long additionalDataId;
    public String additionalDataType; // [ACTIVITY, ORDER]
}
