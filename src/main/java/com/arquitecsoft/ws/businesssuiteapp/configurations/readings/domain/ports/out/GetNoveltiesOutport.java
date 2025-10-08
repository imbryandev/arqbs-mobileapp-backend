package com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.models.Novelty;

import java.util.List;

public interface GetNoveltiesOutport {
    List<Novelty> getNovelties() throws Exception;
}
