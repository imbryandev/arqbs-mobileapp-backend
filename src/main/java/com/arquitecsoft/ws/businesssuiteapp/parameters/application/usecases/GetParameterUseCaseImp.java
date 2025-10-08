package com.arquitecsoft.ws.businesssuiteapp.parameters.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.parameters.domain.models.Parameter;
import com.arquitecsoft.ws.businesssuiteapp.parameters.domain.models.request.GetParameterRequest;
import com.arquitecsoft.ws.businesssuiteapp.parameters.domain.ports.in.GetParameterUseCase;
import com.arquitecsoft.ws.businesssuiteapp.parameters.domain.ports.out.GetParameterOutport;
import com.google.gson.Gson;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class GetParameterUseCaseImp implements GetParameterUseCase {
    static final String TAG = GetParameterUseCaseImp.class.getSimpleName();
    private GetParameterOutport getParameterOutport;

    public GetParameterUseCaseImp(GetParameterOutport getParameterOutport) {
        this.getParameterOutport = getParameterOutport;
    }

    @Override
    public Parameter getParameter(GetParameterRequest request) throws Exception {
        log(TAG, "getParameter request params: " + new Gson().toJson(request));
        try{
            String parameterId = request.getParameterId();
            if(parameterId != null && !parameterId.isEmpty()){
                return getParameterOutport.getParameter(parameterId);
            }else{
                throw new NullPointerException("Null parameters found");
            }
        }catch (Exception e){
            log(TAG, "Error GetParameterUseCaseImp: " + e);
            throw e;
        }
    }
}
