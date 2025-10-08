package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.orders.application.usecases.SetOrdersTechnicianUseCaseImp;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.CausalType;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.in.GetCausalTypeUseCase;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out.GetCausalTypeOutport;

import java.util.List;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class GetCausalTypeUseCaseImp implements GetCausalTypeUseCase {
    static final String TAG = GetCausalTypeUseCaseImp.class.getSimpleName();
    private GetCausalTypeOutport getCausalTypeOutport;

    public GetCausalTypeUseCaseImp(GetCausalTypeOutport getCausalTypeOutport) {
        this.getCausalTypeOutport = getCausalTypeOutport;
    }

    @Override
    public List<CausalType> getCausalType() throws Exception {
        return getCausalTypeOutport.getCausalTypes();
    }
}
