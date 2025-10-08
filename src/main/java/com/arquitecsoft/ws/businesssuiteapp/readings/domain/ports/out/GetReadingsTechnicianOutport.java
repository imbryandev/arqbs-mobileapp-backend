package com.arquitecsoft.ws.businesssuiteapp.readings.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.Reading;

import java.util.List;

public interface GetReadingsTechnicianOutport {
    List<Reading> getReadingsTechnician(String technicianId) throws Exception;
}
