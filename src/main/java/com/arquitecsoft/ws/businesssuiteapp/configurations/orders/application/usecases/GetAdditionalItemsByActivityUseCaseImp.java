package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.ActivityItem;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request.GetAdditionalItemsByActivityRequest;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.in.GetAdditionalItemsByActivityUseCase;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out.GetAdditionalItemsByActivityOutport;
import com.google.gson.Gson;

import java.util.List;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class GetAdditionalItemsByActivityUseCaseImp implements GetAdditionalItemsByActivityUseCase {
    static final String TAG = GetAdditionalItemsByActivityUseCaseImp.class.getSimpleName();
    private GetAdditionalItemsByActivityOutport getAdditionalItemsByActivityOutport;

    public GetAdditionalItemsByActivityUseCaseImp(GetAdditionalItemsByActivityOutport getAdditionalItemsByActivityOutport) {
        this.getAdditionalItemsByActivityOutport = getAdditionalItemsByActivityOutport;
    }

    @Override
    public List<ActivityItem> getAdditionalItemsByActivity(GetAdditionalItemsByActivityRequest request) throws Exception {
        try{
            log(TAG, "getAdditionalItemsByActivity request params: " + new Gson().toJson(request));
            String activityId = request.getActivityId();
            if(activityId != null && !activityId.isEmpty()){

                return getAdditionalItemsByActivityOutport.getAdditionalItemsByActivity(activityId);
            }else{
                throw new NullPointerException("Null parameters found");
            }
        }catch (Exception e) {
            log(TAG, "getAdditionalItemsByActivity error" , e);
            throw e;
        }
    }
}
