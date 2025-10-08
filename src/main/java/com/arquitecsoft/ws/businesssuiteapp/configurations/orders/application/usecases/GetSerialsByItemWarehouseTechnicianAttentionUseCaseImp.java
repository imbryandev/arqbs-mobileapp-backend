package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.SerialItem;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request.GetSerialsByItemWarehouseTechnicianAttentionRequest;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.in.GetSerialsByItemWarehouseTechnicianAttentionUseCase;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out.GetSerialsByItemWarehouseTechnicianAttentionOutport;
import com.google.gson.Gson;

import java.util.List;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class GetSerialsByItemWarehouseTechnicianAttentionUseCaseImp implements GetSerialsByItemWarehouseTechnicianAttentionUseCase {
    static final String TAG = GetSerialsByItemWarehouseTechnicianAttentionUseCaseImp.class.getSimpleName();
    private GetSerialsByItemWarehouseTechnicianAttentionOutport getSerialsByItemWarehouseTechnicianAttentionOutport;

    public GetSerialsByItemWarehouseTechnicianAttentionUseCaseImp(GetSerialsByItemWarehouseTechnicianAttentionOutport getSerialsByItemWarehouseTechnicianAttentionOutport) {
        this.getSerialsByItemWarehouseTechnicianAttentionOutport = getSerialsByItemWarehouseTechnicianAttentionOutport;
    }

    @Override
    public List<SerialItem> getSerialsByItemWarehouseTechnicianAttention(GetSerialsByItemWarehouseTechnicianAttentionRequest request) throws Exception {
        try{

            log(TAG, "getSerialsByItemWarehouseTechnicianAttention request params: " + new Gson().toJson(request));
            String itemId = request.getItemId();
            String warehouseId = request.getWarehouseId();
            String technicianId = request.getTechnicianId();
            String attentionId = request.getAttentionId();
            if(
                itemId != null && !itemId.isEmpty() &&
                warehouseId != null && !warehouseId.isEmpty() &&
                technicianId != null && !technicianId.isEmpty() &&
                attentionId != null && !attentionId.isEmpty()
            ){

                return getSerialsByItemWarehouseTechnicianAttentionOutport.getSerialsByItemWarehouseTechnicianAttention(itemId, warehouseId, technicianId, attentionId);
            }else{
                throw new NullPointerException("Null parameters found");
            }

        }catch(Exception e){
            log(TAG, "getCausalActivity error", e);
            throw e;
        }
    }
}
