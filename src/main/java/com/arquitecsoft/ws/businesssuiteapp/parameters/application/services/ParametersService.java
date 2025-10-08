package com.arquitecsoft.ws.businesssuiteapp.parameters.application.services;

import com.arquitecsoft.ws.businesssuiteapp.parameters.domain.models.Parameter;
import com.arquitecsoft.ws.businesssuiteapp.parameters.domain.models.request.GetParameterRequest;
import com.arquitecsoft.ws.businesssuiteapp.parameters.domain.ports.in.GetParameterUseCase;

public class ParametersService implements GetParameterUseCase {
    private final GetParameterUseCase getParameterUseCase;

    public ParametersService(GetParameterUseCase getParameterUseCase) {
        this.getParameterUseCase = getParameterUseCase;
    }

    public Parameter getParameter(GetParameterRequest request) throws Exception {
        return getParameterUseCase.getParameter(request);
    }
}
