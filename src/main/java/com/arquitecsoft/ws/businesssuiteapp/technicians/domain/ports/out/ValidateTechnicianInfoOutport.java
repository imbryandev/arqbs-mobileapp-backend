package com.arquitecsoft.ws.businesssuiteapp.technicians.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.technicians.domain.models.Technician;

public interface ValidateTechnicianInfoOutport {
    Technician validateTechnicianInfo(String user) throws Exception;
}
