package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.AdditionalDataItem;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request.GetItemsAdditionalDataRequest;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.in.GetItemsAdditionalDataUseCase;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out.GetItemsAdditionalDataOutport;
import com.google.gson.Gson;

import java.util.List;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class GetItemsAdditionalDataUseCaseImp implements GetItemsAdditionalDataUseCase {
    static final String TAG = GetItemsAdditionalDataUseCaseImp.class.getSimpleName();
    private GetItemsAdditionalDataOutport getItemsAdditionalDataOutport;

    public GetItemsAdditionalDataUseCaseImp(GetItemsAdditionalDataOutport getItemsAdditionalDataOutport) {
        this.getItemsAdditionalDataOutport = getItemsAdditionalDataOutport;
    }

    @Override
    public List<AdditionalDataItem> getItemsAdditionalData(GetItemsAdditionalDataRequest request) throws Exception {
        try{
            log(TAG, "getItemsAdditionalData request params: " + new Gson().toJson(request));
            String query = request.getQuery();
            if(query != null && !query.isEmpty()){

                return getItemsAdditionalDataOutport.getItemsAdditionalData(query);
            }else{
                throw new NullPointerException("Null parameters found");
            }
        } catch (Exception e) {
            log(TAG, "getItemsAdditionalData error", e);
            throw e;
        }
    }
}
