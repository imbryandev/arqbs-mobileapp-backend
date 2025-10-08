package com.arquitecsoft.ws.businesssuiteapp.technicians.infrastructure.config;

import com.arquitecsoft.ws.businesssuiteapp.technicians.application.services.TechnicianService;
import com.arquitecsoft.ws.businesssuiteapp.technicians.application.usecases.*;
import com.arquitecsoft.ws.businesssuiteapp.technicians.domain.ports.out.*;
import com.arquitecsoft.ws.businesssuiteapp.technicians.infrastructure.adapters.*;
import org.springframework.context.annotation.*;

@Configuration
public class TechnicianConfig {
    @Bean
    public TechnicianService technicianService(
            ValidateTechnicianAccessOutport validateTechnicianAccessOutport,
            ValidateTechnicianInfoOutport validateTechnicianInfoOutport
    ){
        return new TechnicianService(
            new ValidateTechnicianAccessUseCaseImp(validateTechnicianAccessOutport, validateTechnicianInfoOutport)
        );
    }

    @Bean
    public ValidateTechnicianAccessOutport validateTechnicianAccessOutport(){
        return new ValidateTechnicianAccessAdapter();
    }

    @Bean
    public ValidateTechnicianInfoOutport validateTechnicianInfoOutport(){
        return new ValidateTechnicianInfoAdapter();
    }
}
