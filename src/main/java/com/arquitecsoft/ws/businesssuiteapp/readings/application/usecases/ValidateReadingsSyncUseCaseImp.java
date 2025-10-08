package com.arquitecsoft.ws.businesssuiteapp.readings.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.request.ValidateReadingsSyncRequest;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.ports.in.ValidateReadingsSyncUseCase;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.ports.out.ValidateReadingsSyncOutport;
import com.arquitecsoft.ws.businesssuiteapp.util.models.GenericResponse;
import com.google.gson.Gson;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class ValidateReadingsSyncUseCaseImp implements ValidateReadingsSyncUseCase {
    static final String TAG = ValidateReadingsSyncUseCaseImp.class.getSimpleName();
    private ValidateReadingsSyncOutport validateReadingsSyncOutport;

    public ValidateReadingsSyncUseCaseImp(ValidateReadingsSyncOutport validateReadingsSyncOutport) {
        this.validateReadingsSyncOutport = validateReadingsSyncOutport;
    }

    @Override
    public GenericResponse validateReadingsSync(ValidateReadingsSyncRequest request) {
        log(TAG, "validateReadingsSync request params: " + new Gson().toJson(request));
        try{
            String periodId = request.getPeriodId();
            String technicianId = request.getTechnicianId();
            if(
                periodId != null && !periodId.isEmpty() &&
                technicianId != null && !technicianId.isEmpty()
            ){
                Double periodIdD = Double.parseDouble(periodId);
                Long technicianIdL = Long.valueOf(technicianId);
                return validateReadingsSyncOutport.validateReadingsSync(periodIdD, technicianIdL);
            }else{
                throw new NullPointerException("Null parameters found");
            }
        }catch(Exception e){
            log(TAG, "validateReadingsSync ERROR", e);
            throw e;
        }
    }
}
