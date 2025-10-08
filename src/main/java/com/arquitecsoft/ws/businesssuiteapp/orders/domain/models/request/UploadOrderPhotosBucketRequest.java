package com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UploadOrderPhotosBucketRequest {
    private long orderId;
    private String photo;
    private String fileName;
    private String methodName;
}
