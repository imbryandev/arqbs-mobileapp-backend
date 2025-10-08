package com.arquitecsoft.ws.businesssuiteapp.integrations.application.services;

import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.Bucket;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.request.SendLogAppRequest;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response.SendLogAppResponse;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response.SetContainerFileResponse;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response.SetFileUrlResponse;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.request.SetContainerFileInfoRequest;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.request.UploadFileContainerRequest;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.ports.in.GetBucketUseCase;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.ports.in.SendLogAppUseCase;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.ports.in.SetContainerFileInfoUseCase;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.ports.in.SetContainerFileUseCase;

public class IntegrationsService implements
        GetBucketUseCase,
        SetContainerFileUseCase,
        SetContainerFileInfoUseCase,
        SendLogAppUseCase
{
    private final GetBucketUseCase getBucketUseCase;
    private final SetContainerFileUseCase setContainerFileUseCase;
    private final SetContainerFileInfoUseCase setContainerFileInfoUseCase;
    private final SendLogAppUseCase sendLogAppUseCase;

    public IntegrationsService(
            GetBucketUseCase getBucketUseCase,
            SetContainerFileUseCase setContainerFileUseCase,
            SetContainerFileInfoUseCase setContainerFileInfoUseCase, SendLogAppUseCase sendLogAppUseCase
    ) {
        this.getBucketUseCase = getBucketUseCase;
        this.setContainerFileUseCase = setContainerFileUseCase;
        this.setContainerFileInfoUseCase = setContainerFileInfoUseCase;
        this.sendLogAppUseCase = sendLogAppUseCase;
    }

    public Bucket getBucket() throws Exception{
        return getBucketUseCase.getBucket();
    }

    public SetContainerFileResponse uploadFileContainer(UploadFileContainerRequest request) {
        return setContainerFileUseCase.uploadFileContainer(request);
    }

    public SetFileUrlResponse setContainerFileInfo(SetContainerFileInfoRequest request) throws Exception {
        return setContainerFileInfoUseCase.setContainerFileInfo(request);
    }

    public SendLogAppResponse sendLogApp(SendLogAppRequest request) throws Exception {
        return sendLogAppUseCase.sendLogApp(request);
    }
}
