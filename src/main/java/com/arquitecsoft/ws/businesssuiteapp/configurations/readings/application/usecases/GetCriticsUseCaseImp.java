package com.arquitecsoft.ws.businesssuiteapp.configurations.readings.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.models.Critic;
import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.ports.in.GetCriticsUseCase;
import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.ports.out.GetCriticsOutport;

import java.util.List;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class GetCriticsUseCaseImp implements GetCriticsUseCase {
    static final String TAG = GetCriticsUseCaseImp.class.getSimpleName();
    private final GetCriticsOutport getCriticsOutport;

    public GetCriticsUseCaseImp(GetCriticsOutport getCriticsOutport) {
        this.getCriticsOutport = getCriticsOutport;
    }

    @Override
    public List<Critic> getCritics() throws Exception{
        try{
            return getCriticsOutport.getCritics();
        } catch (Exception e) {
            log(TAG, "getCritics ERROR", e);
            throw e;
        }
    }
}
