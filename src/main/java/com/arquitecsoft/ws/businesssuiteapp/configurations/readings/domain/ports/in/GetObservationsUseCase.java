package com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.ports.in;

import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.models.Observation;

import java.util.List;

public interface GetObservationsUseCase {
    List<Observation> getObservations() throws Exception;
}
