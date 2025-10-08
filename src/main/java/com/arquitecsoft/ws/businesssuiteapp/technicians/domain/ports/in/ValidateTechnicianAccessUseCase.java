package com.arquitecsoft.ws.businesssuiteapp.technicians.domain.ports.in;

import com.arquitecsoft.ws.businesssuiteapp.technicians.domain.models.Technician;
import com.arquitecsoft.ws.businesssuiteapp.technicians.domain.models.request.ValidateTechnicianAccessRequest;
import com.arquitecsoft.ws.businesssuiteapp.technicians.domain.models.response.ValidateTechnicianAccessResponse;

public interface ValidateTechnicianAccessUseCase {
    Technician validateTechnicianAccess(ValidateTechnicianAccessRequest request) throws Exception;
}
