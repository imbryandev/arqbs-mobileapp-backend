package com.arquitecsoft.ws.businesssuiteapp.orders.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response.SetFileUrlResponse;

public interface UploadOrderPhotosBucketOutport {
    SetFileUrlResponse uploadPhotoBucket(long orderId, String fileName, String foto, String methodName) throws Exception;
}
