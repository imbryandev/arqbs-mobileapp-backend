package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactChange {
    public String description;
    public String transactId;
    public String transactParentId;
    public String activityId;
}
