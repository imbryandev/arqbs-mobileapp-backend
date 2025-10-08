package com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SetOrdersTechnicianResponse {
    public int errorCode;
    public String errorMessage;
    private long orderId;
}
