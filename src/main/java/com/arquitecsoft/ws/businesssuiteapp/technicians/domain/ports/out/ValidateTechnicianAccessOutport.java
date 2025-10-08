package com.arquitecsoft.ws.businesssuiteapp.technicians.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.technicians.domain.models.Technician;
import com.arquitecsoft.ws.businesssuiteapp.technicians.domain.models.response.ValidateTechnicianAccessResponse;

public interface ValidateTechnicianAccessOutport {
    Technician validateTechnicianAccessDB(String user, String password) throws Exception;
    ValidateTechnicianAccessResponse validateTechnicianAccessDBV5(String user, String password) throws Exception;
}
