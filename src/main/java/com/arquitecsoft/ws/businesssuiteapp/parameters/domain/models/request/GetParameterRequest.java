package com.arquitecsoft.ws.businesssuiteapp.parameters.domain.models.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetParameterRequest {
    private String parameterId;
}
