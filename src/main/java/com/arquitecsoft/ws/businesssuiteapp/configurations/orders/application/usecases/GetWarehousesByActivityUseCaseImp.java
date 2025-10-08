package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.WarehouseItem;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request.GetWarehousesByActivityRequest;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.in.GetWarehousesByActivityUseCase;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out.GetWarehousesByActivityOutport;
import com.google.gson.Gson;

import java.util.List;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class GetWarehousesByActivityUseCaseImp implements GetWarehousesByActivityUseCase {
    static final String TAG = GetWarehousesByActivityUseCaseImp.class.getSimpleName();
    private GetWarehousesByActivityOutport getWarehousesByActivityOutport;

    public GetWarehousesByActivityUseCaseImp(GetWarehousesByActivityOutport getWarehousesByActivityOutport) {
        this.getWarehousesByActivityOutport = getWarehousesByActivityOutport;
    }

    @Override
    public List<WarehouseItem> getWarehousesByActivity(GetWarehousesByActivityRequest request) throws Exception{
        try{
            log(TAG, "getWarehousesByActivity request params: " + new Gson().toJson(request));
            String activityId = request.getActivityId();
            if(activityId != null && !activityId.isEmpty()){

                return getWarehousesByActivityOutport.getWarehousesByActivity(activityId);
            }else{
                throw new NullPointerException("Null parameters found");
            }
        }catch (Exception e){
            log(TAG, "getWarehousesByActivity error", e);
            throw e;
        }
    }
}
