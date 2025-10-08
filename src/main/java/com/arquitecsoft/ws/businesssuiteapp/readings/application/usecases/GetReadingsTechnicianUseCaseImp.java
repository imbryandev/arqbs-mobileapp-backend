package com.arquitecsoft.ws.businesssuiteapp.readings.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.Reading;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.request.GetReadingsByTechnicianRequest;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.ports.in.GetReadingsTechnicianUseCase;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.ports.out.GetReadingsTechnicianOutport;
import com.google.gson.Gson;

import java.util.List;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class GetReadingsTechnicianUseCaseImp implements GetReadingsTechnicianUseCase {
    static final String TAG = GetReadingsTechnicianUseCaseImp.class.getSimpleName();
    private GetReadingsTechnicianOutport getReadingsTechnicianOutport;

    public GetReadingsTechnicianUseCaseImp(GetReadingsTechnicianOutport getReadingsTechnicianOutport) {
        this.getReadingsTechnicianOutport = getReadingsTechnicianOutport;
    }

    @Override
    public List<Reading> getReadingsTechnician(GetReadingsByTechnicianRequest request) throws Exception {
        log(TAG, "getReadingsTechnician request params: " + new Gson().toJson(request));
        try{
            String technicianId = request.getTechnicianId();
            if(technicianId != null && !technicianId.isEmpty()){
                return getReadingsTechnicianOutport.getReadingsTechnician(technicianId);
            }else{
                throw new NullPointerException("Null parameters found");
            }
        }catch(Exception e){
            log(TAG, "getReadingsTechnician ERROR", e);
            throw e;
        }
    }
}
