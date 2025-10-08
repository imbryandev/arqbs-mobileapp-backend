package com.arquitecsoft.ws.businesssuiteapp.configurations.readings.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.models.Novelty;
import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.ports.in.GetNoveltiesUseCase;
import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.ports.out.GetNoveltiesOutport;

import java.util.List;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class GetNoveltiesUseCaseImp implements GetNoveltiesUseCase {
    static final String TAG = GetNoveltiesUseCaseImp.class.getSimpleName();
    private GetNoveltiesOutport getNoveltiesOutport;

    public GetNoveltiesUseCaseImp(GetNoveltiesOutport getNoveltiesOutport) {
        this.getNoveltiesOutport = getNoveltiesOutport;
    }

    @Override
    public List<Novelty> getNovelties() throws Exception {
        try{
            return getNoveltiesOutport.getNovelties();
        } catch (Exception e) {
            log(TAG, "getNovelties ERROR", e);
            throw e;
        }
    }
}
