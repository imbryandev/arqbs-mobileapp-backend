package com.arquitecsoft.ws.businesssuiteapp.configurations.readings.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.models.Observation;
import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.ports.in.GetObservationsUseCase;
import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.ports.out.GetObservationsOutport;

import java.util.List;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class GetObservationsUseCaseImp implements GetObservationsUseCase {
    static final String TAG = GetObservationsUseCaseImp.class.getSimpleName();
    private GetObservationsOutport getObservationsOutport;

    public GetObservationsUseCaseImp(GetObservationsOutport getObservationsOutport) {
        this.getObservationsOutport = getObservationsOutport;
    }

    @Override
    public List<Observation> getObservations() throws Exception {
        try{
            return getObservationsOutport.getObservations();
        }catch (Exception e) {
            log(TAG, "getCritics ERROR", e);
            throw e;
        }
    }
}
