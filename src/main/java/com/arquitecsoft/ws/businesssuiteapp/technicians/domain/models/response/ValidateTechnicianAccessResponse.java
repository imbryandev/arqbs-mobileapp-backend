package com.arquitecsoft.ws.businesssuiteapp.technicians.domain.models.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ValidateTechnicianAccessResponse {
    private long code;
    private String msg;
    private Object object;
}
