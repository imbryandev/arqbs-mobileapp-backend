package com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.models.Critic;

import java.util.List;

public interface GetCriticsOutport {
    List<Critic> getCritics() throws Exception;
}
