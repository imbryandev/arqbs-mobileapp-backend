package com.arquitecsoft.ws.businesssuiteapp.configurations.readings.application.services;

import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.models.Critic;
import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.models.Novelty;
import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.models.Observation;
import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.ports.in.GetCriticsUseCase;
import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.ports.in.GetNoveltiesUseCase;
import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.ports.in.GetObservationsUseCase;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReadingsConfigurationsService implements
        GetCriticsUseCase,
        GetObservationsUseCase,
        GetNoveltiesUseCase
{
    private final GetCriticsUseCase getCriticsUseCase;
    private final GetObservationsUseCase getObservationsUseCase;
    private final GetNoveltiesUseCase getNoveltiesUseCase;

    public ReadingsConfigurationsService(
            GetCriticsUseCase getCriticsUseCase, GetObservationsUseCase getObservationsUseCase, GetNoveltiesUseCase getNoveltiesUseCase
    ) {
        this.getCriticsUseCase = getCriticsUseCase;
        this.getObservationsUseCase = getObservationsUseCase;
        this.getNoveltiesUseCase = getNoveltiesUseCase;
    }

    public List<Critic> getCritics() throws Exception {
        return getCriticsUseCase.getCritics();
    }

    @Override
    public List<Observation> getObservations() throws Exception{
        return getObservationsUseCase.getObservations();
    }

    public List<Novelty> getNovelties() throws Exception {
        return getNoveltiesUseCase.getNovelties();
    }
}
