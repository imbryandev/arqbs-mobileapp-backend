package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.ActivityItem;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request.GetItemsByTechnicianRequest;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.in.GetItemsByTechnicianUseCase;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out.GetItemsByTechnicianOutport;
import com.google.gson.Gson;

import java.util.List;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class GetItemsByTechnicianUseCaseImp implements GetItemsByTechnicianUseCase {
    private GetItemsByTechnicianOutport getItemsByTechnicianOutport;
    static final String TAG = GetItemsByTechnicianUseCaseImp.class.getSimpleName();

    public GetItemsByTechnicianUseCaseImp(GetItemsByTechnicianOutport getItemsByTechnicianOutport) {
        this.getItemsByTechnicianOutport = getItemsByTechnicianOutport;
    }

    @Override
    public List<ActivityItem> getItemsByTechnician(GetItemsByTechnicianRequest request) throws Exception {
        try{
            log(TAG, "getItemsByTechnician request params: " + new Gson().toJson(request));
            String technicianId = request.getTechnicianId();
            if(technicianId != null && !technicianId.isEmpty()){

                return getItemsByTechnicianOutport.getItemsByTechnician(technicianId);
            }else{
                throw new NullPointerException("Null parameters found");
            }
        }catch (Exception e){
            log(TAG, "getItemsByTechnician error", e);
            throw e;
        }
    }
}
