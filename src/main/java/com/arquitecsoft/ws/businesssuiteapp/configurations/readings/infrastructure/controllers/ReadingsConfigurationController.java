package com.arquitecsoft.ws.businesssuiteapp.configurations.readings.infrastructure.controllers;

import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.application.services.ReadingsConfigurationsService;
import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.models.Critic;
import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.models.Novelty;
import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.models.Observation;
import com.arquitecsoft.ws.businesssuiteapp.util.models.GenericResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/configurations/readings")
public class ReadingsConfigurationController {
    private ReadingsConfigurationsService readingsConfigurationsService;

    public ReadingsConfigurationController(ReadingsConfigurationsService readingsConfigurationsService) {
        this.readingsConfigurationsService = readingsConfigurationsService;
    }

    @GetMapping("/getCritics")
    public ResponseEntity<Object> getCritics(){
        try{
            List<Critic> response = readingsConfigurationsService.getCritics();
            return new ResponseEntity<>(response, HttpStatus.OK);
        }catch(Exception e){
            return new ResponseEntity<>(new GenericResponse(-1, e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/getObservations")
    public ResponseEntity<Object> getObservations(){
        try{
            List<Observation> response = readingsConfigurationsService.getObservations();
            return new ResponseEntity<>(response, HttpStatus.OK);
        }catch(Exception e){
            return new ResponseEntity<>(new GenericResponse(-1, e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/getNovelties")
    public ResponseEntity<Object> getNovelties(){
        try{
            List<Novelty> response = readingsConfigurationsService.getNovelties();
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new GenericResponse(-1, e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
