package com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SetOrdersTechnicianRequest {
    private String ordersList;
    private String addiDataActList;
    private String lastAddiDataActList;
    private String itemActList;
    private String lastItemActList;
    private String addiItemActList;
}
