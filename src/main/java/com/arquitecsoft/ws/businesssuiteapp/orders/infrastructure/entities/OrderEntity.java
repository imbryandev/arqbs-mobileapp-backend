package com.arquitecsoft.ws.businesssuiteapp.orders.infrastructure.entities;

import com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.Order;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class OrderEntity {
    public long productId;
    public long medPointId;
    @Id
    public long orderId;
    public long otStatusId;
    public long workTeamId;
    public long technicianId;
    public String creationDate;
    public String address;
    public String neighborhood;
    public String registry;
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
    public String consecutive;
    private String transactTypeId;
    private String activityType;
    private Integer maxDues;
    private long attentionId;
    public String minPhotos;
    private String routeId;

}
