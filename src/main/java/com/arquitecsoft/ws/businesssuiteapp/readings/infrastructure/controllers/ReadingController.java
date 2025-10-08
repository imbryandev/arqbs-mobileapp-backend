package com.arquitecsoft.ws.businesssuiteapp.readings.infrastructure.controllers;

import com.arquitecsoft.ws.businesssuiteapp.readings.application.services.ReadingService;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.Reading;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.request.GetReadingsByTechnicianRequest;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.request.SetReadingsTechnicianRequest;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.request.ValidateReadingsSyncRequest;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.response.SetReadingsResponse;
import com.arquitecsoft.ws.businesssuiteapp.util.models.GenericResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/readings")
public class ReadingController {
    private final ReadingService readingService;

    public ReadingController(ReadingService readingService) {
        this.readingService = readingService;
    }

    @GetMapping("/getReadingsTechnician")
    public ResponseEntity<Object> getReadingsTechnician(@RequestBody GetReadingsByTechnicianRequest request){
        try{
            List<Reading> response = readingService.getReadingsTechnician(request);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(new GenericResponse(-1, e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/setReadingsTechnician")
    public ResponseEntity<Object> setReadingsTechnician(@RequestBody SetReadingsTechnicianRequest request){
        try{
            SetReadingsResponse response = readingService.setReadingsTechnician(request);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(new GenericResponse(-1, e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/validateReadingsSync")
    public ResponseEntity<Object> validateReadingSync(@RequestBody ValidateReadingsSyncRequest request){
        try{
            GenericResponse response = readingService.validateReadingsSync(request);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(new GenericResponse(-1, e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
