package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.TransactChange;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request.GetTransactChangeRequest;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.in.GetTransactChangeUseCase;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out.GetTransactChangeOutport;
import com.google.gson.Gson;

import java.util.List;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class GetTransactChangeUseCaseImp implements GetTransactChangeUseCase {
    static final String TAG = GetTransactChangeUseCaseImp.class.getSimpleName();
    private GetTransactChangeOutport getTransactChangeOutport;

    public GetTransactChangeUseCaseImp(GetTransactChangeOutport getTransactChangeOutport) {
        this.getTransactChangeOutport = getTransactChangeOutport;
    }

    @Override
    public List<TransactChange> getTransactChange(GetTransactChangeRequest request) throws Exception {
        try{
            log(TAG, "getTransactChange request params: " + new Gson().toJson(request));
            String transactId = request.getTransactId();
            if(transactId != null && !transactId.isEmpty()){

                return getTransactChangeOutport.getTransactChange(transactId);
            }else{
                throw new NullPointerException("Null parameters found");
            }
        }catch (Exception e){
            log(TAG, "getTransactChange error", e);
            throw e;
        }
    }
}
