package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.CausalActivity;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request.GetCausalActivityRequest;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.in.GetCausalActivityUseCase;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out.GetCausalActivityOutport;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.infrastructure.adapters.GetCausalActivityAdapter;
import com.google.gson.Gson;

import java.util.List;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class GetCausalActivityUseCaseImp implements GetCausalActivityUseCase {
    static final String TAG = GetCausalActivityUseCaseImp.class.getSimpleName();
    private GetCausalActivityOutport getCausalActivityOutport;

    public GetCausalActivityUseCaseImp(GetCausalActivityOutport getCausalActivityOutport) {
        this.getCausalActivityOutport = getCausalActivityOutport;
    }

    @Override
    public List<CausalActivity> getCausalActivity(GetCausalActivityRequest request) throws Exception {
        log(TAG, "getCausalActivity request params: " + new Gson().toJson(request));
        try{
            String activityId = request.getActivityId();
            if(activityId != null && !activityId.isEmpty()){

                return getCausalActivityOutport.getCausalActivity(activityId);
            }else{
                throw new NullPointerException("Null parameters found");
            }
        }catch(Exception e){
            log(TAG, "getCausalActivity error", e);
            throw e;
        }
    }
}
