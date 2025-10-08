package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.ActivityItem;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request.GetItemsByAttentionTechnicianRequest;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.in.GetItemsByAttentionTechnicianUseCase;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out.GetItemsByAttentionTechnicianOutport;
import com.google.gson.Gson;

import java.util.List;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class GetItemsByAttentionTechnicianUseCaseImp implements GetItemsByAttentionTechnicianUseCase {
    static final String TAG = GetItemsByAttentionTechnicianUseCaseImp.class.getSimpleName();
    private GetItemsByAttentionTechnicianOutport getItemsByAttentionTechnicianOutport;

    public GetItemsByAttentionTechnicianUseCaseImp(GetItemsByAttentionTechnicianOutport getItemsByAttentionTechnicianOutport) {
        this.getItemsByAttentionTechnicianOutport = getItemsByAttentionTechnicianOutport;
    }

    @Override
    public List<ActivityItem> getItemsByAttentionTechnician(GetItemsByAttentionTechnicianRequest request) throws Exception {
        try{
            log(TAG, "getItemsByAttentionTechnician request params: " + new Gson().toJson(request));
            String technicianId = request.getTechnicianId();
            String attentionId = request.getAttentionId();

            if(
                technicianId != null && !technicianId.isEmpty() &&
                attentionId != null && !attentionId.isEmpty()
            ){

                return getItemsByAttentionTechnicianOutport.getItemsByAttentionTechnician(technicianId, attentionId);
            }else{
                throw new NullPointerException("Null parameters found");
            }
        }catch(Exception e){
            log(TAG, "getCausalActivity error", e);
            throw e;
        }
    }
}
