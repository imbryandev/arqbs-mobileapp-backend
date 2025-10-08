package com.arquitecsoft.ws.businesssuiteapp.readings.domain.ports.in;

import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.request.SetReadingsTechnicianRequest;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.response.SetReadingsResponse;

public interface SetReadingsTechnicianUseCase {
    SetReadingsResponse setReadingsTechnician(SetReadingsTechnicianRequest request) throws Exception;
}
