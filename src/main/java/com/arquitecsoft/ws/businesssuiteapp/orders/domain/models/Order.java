package com.arquitecsoft.ws.businesssuiteapp.orders.domain.models;

import lombok.Data;

import java.util.ArrayList;

@Data
public class Order {
    public long productId;
    public long medPointId;
    public long orderId;
    public long otStatusId;
    public long workTeamId;
    public long technicianId;
    private long assignedUserId;
    public String creationDate;
    public String address;
    public String neighborhood;
    public String registry; //Matricula
    public String meterId;
    public long activityId;
    public String activityDesc;
    public long transactId;
    public long lastTransactId;
    public long causalId;
    public String observation;
    public String execDate;
    public String endExecDate;
    public long causaId;
    public String causalDesc;
    public String causalType;
    public String subscriber;
    public String lastReading;
    public String legCausal;
    public String consecutive; //Radicado
    private String transactTypeId;
    private String activityType;
    private Integer maxDues;
    private long attentionId;
    public String minPhotos;
    ArrayList<String> photos = new ArrayList<>();
    private String latitude;
    private String longitude;
    private String altitude;
    private String coordsSystem;
    private String routeId;
}
