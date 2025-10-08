package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.AdditionalDataOrder;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.in.GetAdditionalDataByOrderUseCase;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out.GetAdditionalDataByOrderOutport;

import java.util.List;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class GetAdditionalDataByOrderUseCaseImp implements GetAdditionalDataByOrderUseCase {
    static final String TAG = GetAdditionalDataByOrderUseCaseImp.class.getSimpleName();
    private GetAdditionalDataByOrderOutport getAdditionalDataByOrderOutport;

    public GetAdditionalDataByOrderUseCaseImp(GetAdditionalDataByOrderOutport getAdditionalDataByOrderOutport) {
        this.getAdditionalDataByOrderOutport = getAdditionalDataByOrderOutport;
    }

    @Override
    public List<AdditionalDataOrder> getAdditionalDataByOrder() throws Exception {
        try{
            return getAdditionalDataByOrderOutport.getAdditionalDataByOrder();
        } catch (Exception e) {
            log(TAG, "getAdditionalDataByOrder error" , e);
            throw e;
        }
    }
}
