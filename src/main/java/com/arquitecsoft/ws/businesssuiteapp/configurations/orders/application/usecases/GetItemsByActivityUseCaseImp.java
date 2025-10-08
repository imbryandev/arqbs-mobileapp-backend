package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.ActivityItem;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request.GetItemsByActivityRequest;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.in.GetItemsByActivityUseCase;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out.GetItemsByActivityOutport;
import com.arquitecsoft.ws.businesssuiteapp.orders.application.usecases.SetOrdersTechnicianUseCaseImp;
import com.google.gson.Gson;

import java.util.List;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class GetItemsByActivityUseCaseImp implements GetItemsByActivityUseCase {
    private GetItemsByActivityOutport getItemsByActivityOutport;
    static final String TAG = GetItemsByActivityUseCaseImp.class.getSimpleName();

    public GetItemsByActivityUseCaseImp(GetItemsByActivityOutport getItemsByActivityOutport) {
        this.getItemsByActivityOutport = getItemsByActivityOutport;
    }

    @Override
    public List<ActivityItem> getItemsByActivity(GetItemsByActivityRequest request) throws Exception {
        try{
            log(TAG, "getItemsByActivity request params: " + new Gson().toJson(request));
            String activityId = request.getActivityId();
            if(activityId != null && !activityId.isEmpty()){

                return getItemsByActivityOutport.getItemsByActivity(activityId);
            }else{
                throw new NullPointerException("Null parameters found");
            }
        }catch (Exception e){
            log(TAG, "getItemsByActivity error", e);
            throw e;
        }
    }
}
