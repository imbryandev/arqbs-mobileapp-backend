package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models;

import lombok.Data;

@Data
public class WarehouseItem {
    public long itemWarehouseId;
    public long warehouseId;
    public String warehouseName;
    public long itemId;
    public long companyId;
    public String companyName;
    public long concChargeId;
    public String conceptName;
    public long activityId;
}
