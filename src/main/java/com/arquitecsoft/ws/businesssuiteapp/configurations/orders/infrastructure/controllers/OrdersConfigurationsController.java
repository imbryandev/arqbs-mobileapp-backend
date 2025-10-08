package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.infrastructure.controllers;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.application.services.OrdersConfigurationsService;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.*;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request.*;
import com.arquitecsoft.ws.businesssuiteapp.util.models.GenericResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/configurations/orders")
public class OrdersConfigurationsController {
    private OrdersConfigurationsService ordersConfigurationsService;

    public OrdersConfigurationsController(OrdersConfigurationsService ordersConfigurationsService) {
        this.ordersConfigurationsService = ordersConfigurationsService;
    }

    @GetMapping("/getCausalType")
    public ResponseEntity<Object> getCausalType(){
        try{
            List<CausalType> response = ordersConfigurationsService.getCausalType();
            return new ResponseEntity<>(response, HttpStatus.OK);
        }catch(Exception e){
            return new ResponseEntity<>(new GenericResponse(-1, e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/getCausalActivity")
    public ResponseEntity<Object> getCausalActivity(@RequestBody GetCausalActivityRequest request){
        try{
            List<CausalActivity> response = ordersConfigurationsService.getCausalActivity(request);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }catch(Exception e){
            return new ResponseEntity<>(new GenericResponse(-1, e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/getItemsByActivity")
    public ResponseEntity<Object> getItemsByActivity(@RequestBody GetItemsByActivityRequest request) {
        try {
            List<ActivityItem> response = ordersConfigurationsService.getItemsByActivity(request);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new GenericResponse(-1, e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/getItemsByTechnician")
    public ResponseEntity<Object> getItemsByTechnician(@RequestBody GetItemsByTechnicianRequest request){
        try{
            List<ActivityItem> response = ordersConfigurationsService.getItemsByTechnician(request);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new GenericResponse(-1, e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/getItemsByAttentionTechnician")
    public ResponseEntity<Object> getItemsByAttentionTechnician(@RequestBody GetItemsByAttentionTechnicianRequest request){
        try{
            List<ActivityItem> response = ordersConfigurationsService.getItemsByAttentionTechnician(request);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new GenericResponse(-1, e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/getSerialsByItemWarehouseTechnician")
    public ResponseEntity<Object> getSerialsByItemWarehouseTechnician(@RequestBody GetSerialsByItemWarehouseTechnicianRequest request){
        try{
            List<SerialItem> response = ordersConfigurationsService.getSerialsByItemWarehouseTechnician(request);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new GenericResponse(-1, e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/getSerialsByItemWarehouseTechnicianAttention")
    public ResponseEntity<Object> getSerialsByItemWarehouseTechnicianAttention(@RequestBody GetSerialsByItemWarehouseTechnicianAttentionRequest request){
        try{
            List<SerialItem> response = ordersConfigurationsService.getSerialsByItemWarehouseTechnicianAttention(request);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }catch (Exception e) {
            return new ResponseEntity<>(new GenericResponse(-1, e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/getWarehousesByActivity")
    public ResponseEntity<Object> getWarehousesByActivity(@RequestBody GetWarehousesByActivityRequest request){
        try{
            List<WarehouseItem> response = ordersConfigurationsService.getWarehousesByActivity(request);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }catch (Exception e) {
            return new ResponseEntity<>(new GenericResponse(-1, e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/getAdditionalDataByActivity")
    public ResponseEntity<Object> getAdditionalDataByActivity(@RequestBody GetAdditionalDataByActivityRequest request){
        try{
            List<AdditionalDataActivity> response = ordersConfigurationsService.getAdditionalDataByActivity(request);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }catch (Exception e) {
            return new ResponseEntity<>(new GenericResponse(-1, e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/getAdditionalDataByOrder")
    public ResponseEntity<Object> getAdditionalDataByOrder(){
        try{
            List<AdditionalDataOrder> response = ordersConfigurationsService.getAdditionalDataByOrder();
            return new ResponseEntity<>(response, HttpStatus.OK);
        }catch (Exception e) {
            return new ResponseEntity<>(new GenericResponse(-1, e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/getItemsAdditionalData")
    public ResponseEntity<Object> getItemsAdditionalData(@RequestBody GetItemsAdditionalDataRequest request){
        try{
            List<AdditionalDataItem> response = ordersConfigurationsService.getItemsAdditionalData(request);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }catch (Exception e) {
            return new ResponseEntity<>(new GenericResponse(-1, e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/getTransactChange")
    public ResponseEntity<Object> getTransactChange(@RequestBody GetTransactChangeRequest request){
        try{
            List<TransactChange> response = ordersConfigurationsService.getTransactChange(request);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }catch (Exception e) {
            return new ResponseEntity<>(new GenericResponse(-1, e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/getAdditionalItemsByActivity")
    public ResponseEntity<Object> getAdditionalItemsByActivity(@RequestBody GetAdditionalItemsByActivityRequest request){
        try{
            List<ActivityItem> response = ordersConfigurationsService.getAdditionalItemsByActivity(request);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }catch (Exception e) {
            return new ResponseEntity<>(new GenericResponse(-1, e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/getOrderActivities")
    public ResponseEntity<Object> getOrderActivities(){
        try{
            List<ActivityOrder> response = ordersConfigurationsService.getOrderActivities();
            return new ResponseEntity<>(response, HttpStatus.OK);
        }catch (Exception e) {
            return new ResponseEntity<>(new GenericResponse(-1, e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
