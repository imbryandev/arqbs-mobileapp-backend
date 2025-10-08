package com.arquitecsoft.ws.businesssuiteapp.readings.domain.ports.in;

import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response.SetFileUrlResponse;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.request.UploadReadingPhotosBucketRequest;

public interface UploadReadingPhotosBucketUseCase {
    SetFileUrlResponse uploadPhotosBucket(UploadReadingPhotosBucketRequest request) throws Exception;
}
