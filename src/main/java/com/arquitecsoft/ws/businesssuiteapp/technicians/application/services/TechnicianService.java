package com.arquitecsoft.ws.businesssuiteapp.technicians.application.services;

import com.arquitecsoft.ws.businesssuiteapp.technicians.domain.models.Technician;
import com.arquitecsoft.ws.businesssuiteapp.technicians.domain.models.request.ValidateTechnicianAccessRequest;
import com.arquitecsoft.ws.businesssuiteapp.technicians.domain.ports.in.ValidateTechnicianAccessUseCase;
import org.springframework.stereotype.Service;

@Service
public class TechnicianService implements ValidateTechnicianAccessUseCase {
    private final ValidateTechnicianAccessUseCase validateTechnicianAccessUseCase;

    public TechnicianService(ValidateTechnicianAccessUseCase validateTechnicianAccessUseCase) {
        this.validateTechnicianAccessUseCase = validateTechnicianAccessUseCase;
    }

    public Technician validateTechnicianAccess(ValidateTechnicianAccessRequest request) throws Exception {
        return validateTechnicianAccessUseCase.validateTechnicianAccess(request);
    }
}
