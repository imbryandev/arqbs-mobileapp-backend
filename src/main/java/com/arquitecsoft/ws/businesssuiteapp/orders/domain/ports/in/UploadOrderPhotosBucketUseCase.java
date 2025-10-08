package com.arquitecsoft.ws.businesssuiteapp.orders.domain.ports.in;

import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response.SetFileUrlResponse;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.request.UploadOrderPhotosBucketRequest;

public interface UploadOrderPhotosBucketUseCase {
    SetFileUrlResponse uploadPhotoBucket(UploadOrderPhotosBucketRequest request) throws Exception;
}
