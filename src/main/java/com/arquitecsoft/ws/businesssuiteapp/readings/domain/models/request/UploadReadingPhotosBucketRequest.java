package com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.request;

import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.Reading;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UploadReadingPhotosBucketRequest {
    private Long readingId;
    private String fileName;
    private String photo;
    private String methodName;
}
