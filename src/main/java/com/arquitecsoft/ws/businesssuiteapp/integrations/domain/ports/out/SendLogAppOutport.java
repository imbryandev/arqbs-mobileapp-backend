package com.arquitecsoft.ws.businesssuiteapp.integrations.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response.SendLogAppResponse;
import com.arquitecsoft.ws.businesssuiteapp.parameters.domain.models.Parameter;

import java.util.HashMap;

public interface SendLogAppOutport {
    SendLogAppResponse sendLogApp(String route) throws Exception;
    HashMap<String, Parameter> getParamsSendFileByOrder() throws Exception;
}
