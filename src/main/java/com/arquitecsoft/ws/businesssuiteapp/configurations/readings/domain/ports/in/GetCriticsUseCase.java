package com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.ports.in;

import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.models.Critic;

import java.util.List;

public interface GetCriticsUseCase {
    List<Critic> getCritics() throws Exception;
}
