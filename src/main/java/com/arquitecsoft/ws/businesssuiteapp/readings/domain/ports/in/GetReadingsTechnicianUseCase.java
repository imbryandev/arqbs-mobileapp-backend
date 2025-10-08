package com.arquitecsoft.ws.businesssuiteapp.readings.domain.ports.in;

import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.Reading;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.request.GetReadingsByTechnicianRequest;

import java.util.List;

public interface GetReadingsTechnicianUseCase {
    List<Reading> getReadingsTechnician(GetReadingsByTechnicianRequest request) throws Exception;
}
