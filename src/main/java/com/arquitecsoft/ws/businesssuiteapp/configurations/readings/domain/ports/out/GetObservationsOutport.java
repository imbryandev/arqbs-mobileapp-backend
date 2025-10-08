package com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.models.Observation;

import java.util.List;

public interface GetObservationsOutport {
    List<Observation> getObservations() throws Exception;
}
