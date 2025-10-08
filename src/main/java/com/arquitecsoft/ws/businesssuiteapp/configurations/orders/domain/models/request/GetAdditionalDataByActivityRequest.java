package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetAdditionalDataByActivityRequest {
    private String activityId;
}
