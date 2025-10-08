package com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SendLogApp {
    public Integer errorId;
    public String errorMessage;
    public String orderTrabId;
    public String syncDate;
    public String errorType;
    public String technicianId;
}
