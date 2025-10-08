package com.arquitecsoft.ws.businesssuiteapp.readings.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response.SetFileUrlResponse;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.request.UploadReadingPhotosBucketRequest;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.ports.in.UploadReadingPhotosBucketUseCase;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.ports.out.UploadReadingPhotosBucketOutport;
import com.google.gson.Gson;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class UploadReadingPhotosBucketUseCaseImp implements UploadReadingPhotosBucketUseCase {
    static final String TAG = UploadReadingPhotosBucketUseCaseImp.class.getSimpleName();
    private UploadReadingPhotosBucketOutport uploadReadingPhotosBucketOutport;

    public UploadReadingPhotosBucketUseCaseImp(UploadReadingPhotosBucketOutport uploadReadingPhotosBucketOutport) {
        this.uploadReadingPhotosBucketOutport = uploadReadingPhotosBucketOutport;
    }

    @Override
    public SetFileUrlResponse uploadPhotosBucket(UploadReadingPhotosBucketRequest request) throws Exception {
        try{
            log(TAG, "setReadingsTechnician request params: " + new Gson().toJson(request));
            Long readingId = request.getReadingId();
            String fileName = request.getFileName();
            String photo = request.getPhoto();
            String methodName = request.getMethodName();

            return uploadReadingPhotosBucketOutport.uploadPhotoBucket(readingId, fileName, photo, methodName);
        }catch(Exception e){
            log(TAG, "setReadingsTechnician ERROR", e);
            throw e;
        }
    }
}
