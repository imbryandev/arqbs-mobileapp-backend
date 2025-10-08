package com.arquitecsoft.ws.businesssuiteapp.integrations.domain.ports.in;

import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response.SetFileUrlResponse;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.request.SetContainerFileInfoRequest;

public interface SetContainerFileInfoUseCase {
    SetFileUrlResponse setContainerFileInfo(SetContainerFileInfoRequest request) throws Exception;
}
