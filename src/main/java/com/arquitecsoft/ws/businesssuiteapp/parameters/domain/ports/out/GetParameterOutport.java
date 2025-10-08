package com.arquitecsoft.ws.businesssuiteapp.parameters.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.parameters.domain.models.Parameter;

public interface GetParameterOutport {
    Parameter getParameter(String parameterId) throws Exception;
}
