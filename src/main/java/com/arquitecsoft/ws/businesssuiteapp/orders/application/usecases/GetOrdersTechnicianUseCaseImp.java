package com.arquitecsoft.ws.businesssuiteapp.orders.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.Order;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.request.GetOrdersTechnicianRequest;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.ports.in.GetOrdersTechnicianUseCase;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.ports.out.GetOrdersTechnicianOutport;
import com.arquitecsoft.ws.businesssuiteapp.util.Util;
import com.google.gson.Gson;

import javax.xml.ws.WebServiceContext;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class GetOrdersTechnicianUseCaseImp implements GetOrdersTechnicianUseCase {

    static final String TAG = GetOrdersTechnicianUseCaseImp.class.getSimpleName();
    private final GetOrdersTechnicianOutport getOrdersTechnicianOutport;

    public GetOrdersTechnicianUseCaseImp(GetOrdersTechnicianOutport getOrdersTechnicianOutport) {
        this.getOrdersTechnicianOutport = getOrdersTechnicianOutport;
    }

    @Override
    public List<Order> getOrdersTechnician(GetOrdersTechnicianRequest request) throws Exception {
            log(TAG, "getOrdersTechnician request params: " + new Gson().toJson(request));
        try{
            String technicianId = request.getTechnicianId();
            if(technicianId != null && !technicianId.isEmpty()){
                return getOrdersTechnicianOutport.getOrdersTechnician(technicianId);
            }else{
                throw new NullPointerException("Null parameters found");
            }
        }catch (Exception e){
            log(TAG, "Error GetOrdersTechnicianUseCaseImp: " + e);
            throw e;
        }
    }
}
