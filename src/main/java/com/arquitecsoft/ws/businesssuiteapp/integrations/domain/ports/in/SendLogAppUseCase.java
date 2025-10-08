package com.arquitecsoft.ws.businesssuiteapp.integrations.domain.ports.in;

import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.request.SendLogAppRequest;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response.SendLogAppResponse;

import java.util.List;

public interface SendLogAppUseCase {
    SendLogAppResponse sendLogApp(SendLogAppRequest request) throws Exception;
}
