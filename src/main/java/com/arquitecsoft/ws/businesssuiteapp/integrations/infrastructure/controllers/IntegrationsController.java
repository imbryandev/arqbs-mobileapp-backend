package com.arquitecsoft.ws.businesssuiteapp.integrations.infrastructure.controllers;

import com.arquitecsoft.ws.businesssuiteapp.integrations.application.services.IntegrationsService;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.request.SendLogAppRequest;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response.SendLogAppResponse;
import com.arquitecsoft.ws.businesssuiteapp.util.models.GenericResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/integrations")
public class IntegrationsController {
    private IntegrationsService integrationsService;

    public IntegrationsController(IntegrationsService integrationsService) {
        this.integrationsService = integrationsService;
    }

    @PostMapping("/sendLogApp")
    public ResponseEntity<Object> sendLogApp(@RequestBody SendLogAppRequest request){
        try{
            SendLogAppResponse response = integrationsService.sendLogApp(request);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new GenericResponse(-1, e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
