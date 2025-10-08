package com.arquitecsoft.ws.businesssuiteapp.orders.application.services;

import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response.SetFileUrlResponse;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.Order;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.request.GetOrdersTechnicianRequest;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.request.UploadOrderPhotosBucketRequest;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.response.SetOrdersTechnicianResponse;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.request.SetOrdersTechnicianRequest;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.ports.in.GetOrdersTechnicianUseCase;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.ports.in.SetOrdersTechnicianUseCase;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.ports.in.UploadOrderPhotosBucketUseCase;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService implements GetOrdersTechnicianUseCase, SetOrdersTechnicianUseCase, UploadOrderPhotosBucketUseCase {

    private final GetOrdersTechnicianUseCase getOrdersTechnicianUseCase;
    private final SetOrdersTechnicianUseCase setOrdersTechnicianUseCase;
    private final UploadOrderPhotosBucketUseCase uploadOrderPhotosBucketUseCase;

    public OrderService(GetOrdersTechnicianUseCase getOrdersTechnicianUseCase, SetOrdersTechnicianUseCase setOrdersTechnicianUseCase, UploadOrderPhotosBucketUseCase uploadOrderPhotosBucketUseCase) {
        this.getOrdersTechnicianUseCase = getOrdersTechnicianUseCase;
        this.setOrdersTechnicianUseCase = setOrdersTechnicianUseCase;
        this.uploadOrderPhotosBucketUseCase = uploadOrderPhotosBucketUseCase;
    }

    public List<Order> getOrdersTechnician(GetOrdersTechnicianRequest request) throws Exception {
        return getOrdersTechnicianUseCase.getOrdersTechnician(request);
    }

    public SetOrdersTechnicianResponse setOrdersTechnician(SetOrdersTechnicianRequest request) throws Exception {
        return setOrdersTechnicianUseCase.setOrdersTechnician(request);
    }

    public SetFileUrlResponse uploadPhotoBucket(UploadOrderPhotosBucketRequest request) throws Exception {
        return uploadOrderPhotosBucketUseCase.uploadPhotoBucket(request);
    }
}
