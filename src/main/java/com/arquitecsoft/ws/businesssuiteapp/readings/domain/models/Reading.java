package com.arquitecsoft.ws.businesssuiteapp.readings.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Reading {
    private Long readingId;
    private String routeId;
    private String contract;
    private String product;
    private String address;
    private String neighborhood;
    private String meterId;
    private Double observationId;
    private Long technicianId;
    private String dateTime;
    private String status;
    private Double useId;
    private String useDescription;
    private Double stratumId;
    private Double serviceId;
    private Double conceptId;
    private Long currentReading;
    private Double reading;
    private Double averageConsumption;
    private Double causalId;
    private String causalName;
    private Double noveltyId;
    private String noveltyDescription;
    private Double readingOrder;
    private Double periodId;
    private ArrayList<String> photo;
    private String minPhotoNumber;
    private String maxPhotoNumber;
    private String registration;
    private String brand;
    private String location;
    private String readingType;
    private String readingTypeDescription;
    private Double technicalStateId;
    private String technicalStateDescription;
    private String latitude;
    private String longitude;
    private String altitude;
    private String coordsSystem;
    private String subscriber;
    private String readingOrderId;
}
