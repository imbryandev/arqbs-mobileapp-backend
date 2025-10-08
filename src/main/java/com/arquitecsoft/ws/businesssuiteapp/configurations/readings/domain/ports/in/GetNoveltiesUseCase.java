package com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.ports.in;

import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.models.Novelty;

import java.util.List;

public interface GetNoveltiesUseCase {
    List<Novelty> getNovelties() throws Exception;
}
