package com.arquitecsoft.ws.businesssuiteapp.technicians.domain.models.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ValidateTechnicianAccessRequest {
    private String user;
    private String password;
    private String dbType;
}
