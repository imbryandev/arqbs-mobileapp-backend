package com.arquitecsoft.ws.businesssuiteapp.technicians.infrastructure.controllers;

import com.arquitecsoft.ws.businesssuiteapp.technicians.application.services.TechnicianService;
import com.arquitecsoft.ws.businesssuiteapp.technicians.domain.models.Technician;
import com.arquitecsoft.ws.businesssuiteapp.technicians.domain.models.request.ValidateTechnicianAccessRequest;
import com.arquitecsoft.ws.businesssuiteapp.technicians.domain.models.response.ValidateTechnicianAccessResponse;
import com.arquitecsoft.ws.businesssuiteapp.util.models.GenericResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/technician")
public class TechnicianController {
    private TechnicianService technicianService;

    public TechnicianController(TechnicianService technicianService) {
        this.technicianService = technicianService;
    }

    @PostMapping("/validateTechnicianAccess")
    public ResponseEntity<Object> validateTechnicianAccess(@RequestBody ValidateTechnicianAccessRequest request){
        try{
            Technician response = technicianService.validateTechnicianAccess(request);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(new GenericResponse(-1, e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
