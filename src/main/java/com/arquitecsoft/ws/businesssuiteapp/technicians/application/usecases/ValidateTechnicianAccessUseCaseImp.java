package com.arquitecsoft.ws.businesssuiteapp.technicians.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.technicians.domain.models.Technician;
import com.arquitecsoft.ws.businesssuiteapp.technicians.domain.models.request.ValidateTechnicianAccessRequest;
import com.arquitecsoft.ws.businesssuiteapp.technicians.domain.models.request.ValidateTechnicianInfoRequest;
import com.arquitecsoft.ws.businesssuiteapp.technicians.domain.models.response.ValidateTechnicianAccessResponse;
import com.arquitecsoft.ws.businesssuiteapp.technicians.domain.ports.in.ValidateTechnicianAccessUseCase;
import com.arquitecsoft.ws.businesssuiteapp.technicians.domain.ports.out.ValidateTechnicianAccessOutport;
import com.arquitecsoft.ws.businesssuiteapp.technicians.domain.ports.out.ValidateTechnicianInfoOutport;
import com.arquitecsoft.ws.businesssuiteapp.util.enums.DbTypeEnum;
import com.google.gson.Gson;

import java.util.Objects;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class ValidateTechnicianAccessUseCaseImp implements ValidateTechnicianAccessUseCase {
    static final String TAG = ValidateTechnicianAccessUseCaseImp.class.getSimpleName();
    private ValidateTechnicianAccessOutport validateTechnicianAccessOutport;
    //TODO: this.validateTechnicianInfoUseCase is null
//    private TechnicianService technicianService;
    private ValidateTechnicianInfoOutport validateTechnicianInfoOutport;

    public ValidateTechnicianAccessUseCaseImp(ValidateTechnicianAccessOutport validateTechnicianAccessOutport, ValidateTechnicianInfoOutport validateTechnicianInfoOutport) {
        this.validateTechnicianAccessOutport = validateTechnicianAccessOutport;
        this.validateTechnicianInfoOutport = validateTechnicianInfoOutport;
    }

    @Override
    public Technician validateTechnicianAccess(ValidateTechnicianAccessRequest request) throws Exception {
        log(TAG, "validateTechnicianAccess request params: " + new Gson().toJson(request));
        try{
            String user = request.getUser();
            String password = request.getPassword();
            String dbType = request.getDbType();

            Technician technician = new Technician();
            technician.setTechnicianName(user);
            technician.setErrorId(-1);
            technician.setErrorMessage("El técnico no existe o la contraseña es incorrecta.");

            if(
                user != null && !user.isEmpty() &&
                password != null && !password.isEmpty() &&
                dbType != null && !dbType.isEmpty()
            ){

                if(Objects.equals(DbTypeEnum.DB_V5.getName(), dbType)){
                    ValidateTechnicianAccessResponse validateAccess = validateTechnicianAccessOutport.validateTechnicianAccessDBV5(user, password);
                    if(validateAccess != null && validateAccess.getCode() == 0){
                        return validateTechnicianInfoOutport.validateTechnicianInfo(user);
                    }else{
                        return technician;
                    }
                }else{
                    return validateTechnicianAccessOutport.validateTechnicianAccessDB(user, password);
                }

            }else{
                throw new NullPointerException("Null parameters found");
            }
        }catch (Exception e) {
            log(TAG, "ValidateTechnicianAccessUseCaseImp ERROR", e);
            throw e;
        }
    }
}
