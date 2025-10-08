package com.arquitecsoft.ws.businesssuiteapp.readings.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response.SetFileUrlResponse;

public interface UploadReadingPhotosBucketOutport {
    SetFileUrlResponse uploadPhotoBucket(long readingId, String fileName, String foto, String methodName) throws Exception;
}
