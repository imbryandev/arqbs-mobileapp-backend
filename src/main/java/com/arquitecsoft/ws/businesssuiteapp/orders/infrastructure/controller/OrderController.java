package com.arquitecsoft.ws.businesssuiteapp.orders.infrastructure.controller;

import com.arquitecsoft.ws.businesssuiteapp.orders.application.services.OrderService;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.Order;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.response.SetOrdersTechnicianResponse;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.request.GetOrdersTechnicianRequest;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.request.SetOrdersTechnicianRequest;
import com.arquitecsoft.ws.businesssuiteapp.util.models.GenericResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/getOrdersTechnician")
    public ResponseEntity<Object> getOrdersTechnician(@RequestBody GetOrdersTechnicianRequest request){
        try{
            List<Order> response = orderService.getOrdersTechnician(request);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(new GenericResponse(-1, e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/setOrdersTechnician")
    public ResponseEntity<Object> setOrdersTechnician(@RequestBody SetOrdersTechnicianRequest request){
        try{
            SetOrdersTechnicianResponse response = orderService.setOrdersTechnician(request);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(new GenericResponse(-1, e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
