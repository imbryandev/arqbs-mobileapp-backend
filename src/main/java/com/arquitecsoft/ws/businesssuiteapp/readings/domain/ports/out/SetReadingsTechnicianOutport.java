package com.arquitecsoft.ws.businesssuiteapp.readings.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.Reading;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.response.SetReadingsResponse;

import java.util.List;

public interface SetReadingsTechnicianOutport {
    SetReadingsResponse setReadingsTechnician(Reading reading) throws Exception;
}
