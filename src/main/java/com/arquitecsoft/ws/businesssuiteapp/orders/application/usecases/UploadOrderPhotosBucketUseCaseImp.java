package com.arquitecsoft.ws.businesssuiteapp.orders.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response.SetFileUrlResponse;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.request.UploadOrderPhotosBucketRequest;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.ports.in.UploadOrderPhotosBucketUseCase;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.ports.out.UploadOrderPhotosBucketOutport;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class UploadOrderPhotosBucketUseCaseImp implements UploadOrderPhotosBucketUseCase{
    static final String TAG = UploadOrderPhotosBucketUseCaseImp.class.getSimpleName();
    private UploadOrderPhotosBucketOutport uploadOrderPhotosBucketOutport;

    public UploadOrderPhotosBucketUseCaseImp(UploadOrderPhotosBucketOutport uploadOrderPhotosBucketOutport) {
        this.uploadOrderPhotosBucketOutport = uploadOrderPhotosBucketOutport;
    }

    @Override
    public SetFileUrlResponse uploadPhotoBucket(UploadOrderPhotosBucketRequest request) throws Exception {
        try{
            long order = request.getOrderId();
            String photo = request.getPhoto();
            String method_name = request.getMethodName();
            String fileName = request.getFileName();

            return uploadOrderPhotosBucketOutport.uploadPhotoBucket(order, fileName, photo, method_name);
        }catch (Exception e){
            log(TAG, "Error GetOrdersTechnicianUseCaseImp: " + e);
            throw e;
        }
    }
}
