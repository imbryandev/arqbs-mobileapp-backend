package com.arquitecsoft.ws.businesssuiteapp.readings.domain.ports.in;

import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.request.ValidateReadingsSyncRequest;
import com.arquitecsoft.ws.businesssuiteapp.util.models.GenericResponse;

public interface ValidateReadingsSyncUseCase {
    GenericResponse validateReadingsSync(ValidateReadingsSyncRequest request);
}
