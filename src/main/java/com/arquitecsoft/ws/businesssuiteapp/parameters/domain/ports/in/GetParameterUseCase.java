package com.arquitecsoft.ws.businesssuiteapp.parameters.domain.ports.in;

import com.arquitecsoft.ws.businesssuiteapp.parameters.domain.models.Parameter;
import com.arquitecsoft.ws.businesssuiteapp.parameters.domain.models.request.GetParameterRequest;

public interface GetParameterUseCase {
    Parameter getParameter(GetParameterRequest request) throws Exception;
}
