package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.SerialItem;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request.GetItemsByAttentionTechnicianRequest;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request.GetSerialsByItemWarehouseTechnicianRequest;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.in.GetSerialsByItemWarehouseTechnicianUseCase;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out.GetSerialsByItemWarehouseTechnicianOutport;
import com.google.gson.Gson;

import java.util.List;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class GetSerialsByItemWarehouseTechnicianUseCaseImp implements GetSerialsByItemWarehouseTechnicianUseCase {
    static final String TAG = GetSerialsByItemWarehouseTechnicianUseCaseImp.class.getSimpleName();
    private GetSerialsByItemWarehouseTechnicianOutport getSerialsByItemWarehouseTechnicianOutport;

    public GetSerialsByItemWarehouseTechnicianUseCaseImp(GetSerialsByItemWarehouseTechnicianOutport getSerialsByItemWarehouseTechnicianOutport) {
        this.getSerialsByItemWarehouseTechnicianOutport = getSerialsByItemWarehouseTechnicianOutport;
    }

    @Override
    public List<SerialItem> getSerialsByItemWarehouseTechnician(GetSerialsByItemWarehouseTechnicianRequest request) throws Exception {
        try{
            log(TAG, "getSerialsByItemWarehouseTechnician request params: " + new Gson().toJson(request));
            String itemId = request.getItemId();
            String warehouseId = request.getWarehouseId();
            String technicianId = request.getTechnicianId();
            if(
                itemId != null && !itemId.isEmpty() &&
                warehouseId != null && !warehouseId.isEmpty() &&
                technicianId != null && !technicianId.isEmpty()
            ){

                return getSerialsByItemWarehouseTechnicianOutport.getSerialsByItemWarehouseTechnician(itemId, warehouseId, technicianId);
            }else{
                throw new NullPointerException("Null parameters found");
            }
        }catch (Exception e){
            log(TAG, "getSerialsByItemWarehouseTechnician error", e);
            throw e;
        }
    }
}
