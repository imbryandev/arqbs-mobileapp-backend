package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.ActivityOrder;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.in.GetOrderActivitiesUseCase;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out.GetOrderActivitiesOutport;

import java.util.List;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class GetOrderActivitiesUseCaseImp implements GetOrderActivitiesUseCase {
    static final String TAG = GetSerialsByItemWarehouseTechnicianUseCaseImp.class.getSimpleName();
    private GetOrderActivitiesOutport getOrderActivitiesOutport;

    public GetOrderActivitiesUseCaseImp(GetOrderActivitiesOutport getOrderActivitiesOutport) {
        this.getOrderActivitiesOutport = getOrderActivitiesOutport;
    }

    @Override
    public List<ActivityOrder> getOrderActivities() throws Exception {
        try{
            return getOrderActivitiesOutport.getOrderActivities();
        }catch (Exception e){
            log(TAG, "getSerialsByItemWarehouseTechnician error", e);
            throw e;
        }
    }
}
