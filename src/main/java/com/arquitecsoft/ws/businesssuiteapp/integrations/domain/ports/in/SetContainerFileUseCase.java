package com.arquitecsoft.ws.businesssuiteapp.integrations.domain.ports.in;

import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response.SetContainerFileResponse;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.request.UploadFileContainerRequest;

public interface SetContainerFileUseCase {
    SetContainerFileResponse uploadFileContainer(UploadFileContainerRequest request);
}
