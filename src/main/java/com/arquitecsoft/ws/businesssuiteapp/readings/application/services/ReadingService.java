package com.arquitecsoft.ws.businesssuiteapp.readings.application.services;

import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response.SetFileUrlResponse;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.*;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.request.*;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.response.SetReadingsResponse;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.ports.in.*;
import com.arquitecsoft.ws.businesssuiteapp.util.models.GenericResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReadingService implements GetReadingsTechnicianUseCase, SetReadingsTechnicianUseCase, UploadReadingPhotosBucketUseCase, ValidateReadingsSyncUseCase {

    private final GetReadingsTechnicianUseCase getReadingsTechnicianUseCase;
    private final SetReadingsTechnicianUseCase setReadingsTechnicianUseCase;
    private final UploadReadingPhotosBucketUseCase uploadReadingPhotosBucketUseCase;
    private final ValidateReadingsSyncUseCase validateReadingsSyncUseCase;

    public ReadingService(GetReadingsTechnicianUseCase getReadingsTechnicianUseCase, SetReadingsTechnicianUseCase setReadingsTechnicianUseCase, UploadReadingPhotosBucketUseCase uploadReadingPhotosBucketUseCase, ValidateReadingsSyncUseCase validateReadingsSyncUseCase) {
        this.getReadingsTechnicianUseCase = getReadingsTechnicianUseCase;
        this.setReadingsTechnicianUseCase = setReadingsTechnicianUseCase;
        this.uploadReadingPhotosBucketUseCase = uploadReadingPhotosBucketUseCase;
        this.validateReadingsSyncUseCase = validateReadingsSyncUseCase;
    }

    public List<Reading> getReadingsTechnician(GetReadingsByTechnicianRequest request) throws Exception {
        return getReadingsTechnicianUseCase.getReadingsTechnician(request);
    }

    public SetReadingsResponse setReadingsTechnician(SetReadingsTechnicianRequest request) throws Exception {
        return setReadingsTechnicianUseCase.setReadingsTechnician(request);
    }

    public SetFileUrlResponse uploadPhotosBucket(UploadReadingPhotosBucketRequest request) throws Exception {
        return uploadReadingPhotosBucketUseCase.uploadPhotosBucket(request);
    }

    public GenericResponse validateReadingsSync(ValidateReadingsSyncRequest request) {
        return validateReadingsSyncUseCase.validateReadingsSync(request);
    }
}
