package com.arquitecsoft.ws.businesssuiteapp.integrations.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response.SetFileUrlResponse;

public interface SetContainerFileInfoOutport {
    SetFileUrlResponse setContainerFileInfo(Long identity, int identityType, String fileName, String url, String checkSum, int bucketId) throws Exception;
}
