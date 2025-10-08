package com.arquitecsoft.ws.businesssuiteapp.integrations.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.ContainerFile;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response.SetContainerFileResponse;

public interface UploadFileContainerOutport {
    SetContainerFileResponse uploadFileContainerType1(String urlService, ContainerFile containerFile, String methodName);
    SetContainerFileResponse uploadFileContainerType2(String urlService, ContainerFile containerFile, String compartment, String base64) throws Exception;
}
