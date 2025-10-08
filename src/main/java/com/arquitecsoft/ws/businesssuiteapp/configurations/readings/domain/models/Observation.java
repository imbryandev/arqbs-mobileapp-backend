package com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.models;

import lombok.Data;

@Data
public class Observation {
    private double observationId;
    private String name;
    private String causalNuReading;
    private String photoRequired;
    private String readingRequired;
    private int order;
}
