package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.AdditionalDataActivity;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request.GetAdditionalDataByActivityRequest;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.in.GetAdditionalDataByActivityUseCase;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out.GetAdditionalDataByActivityOutport;
import com.google.gson.Gson;

import java.util.List;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class GetAdditionalDataByActivityUseCaseImp implements GetAdditionalDataByActivityUseCase {
    static final String TAG = GetAdditionalDataByActivityUseCaseImp.class.getSimpleName();
    private GetAdditionalDataByActivityOutport getAdditionalDataByActivityOutport;

    public GetAdditionalDataByActivityUseCaseImp(GetAdditionalDataByActivityOutport getAdditionalDataByActivityOutport) {
        this.getAdditionalDataByActivityOutport = getAdditionalDataByActivityOutport;
    }

    @Override
    public List<AdditionalDataActivity> getAdditionalDataByActivity(GetAdditionalDataByActivityRequest request) throws Exception {
        try{
            log(TAG, "getAdditionalDataByActivity request params: " + new Gson().toJson(request));
            String activityId = request.getActivityId();
            if(activityId != null && !activityId.isEmpty()){

                return getAdditionalDataByActivityOutport.getAdditionalDataByActivity(activityId);
            }else{
                throw new NullPointerException("Null parameters found");
            }
        }catch(Exception e){
            log(TAG, "getAdditionalDataByActivity error", e);
            throw e;
        }
    }
}
