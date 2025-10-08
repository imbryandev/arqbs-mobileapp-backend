package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models;

public class SerialItem {
    private String serial;
    private long itemId;
    private long technicianId;
    private Integer idItWarehouseItem;
    private Integer attentionId;
    private String activityType;
    private long orderTrabId;
    private String selected;

    public SerialItem(String serial, long itemId, long technicianId, Integer idItWarehouseItem, Integer attentionId, String activityType, long orderTrabId, String selected) {
        this.serial = serial;
        this.itemId = itemId;
        this.technicianId = technicianId;
        this.idItWarehouseItem = idItWarehouseItem;
        this.attentionId = attentionId;
        this.activityType = activityType;
        this.orderTrabId = orderTrabId;
        this.selected = selected;
    }

    public SerialItem() {
    }

    public String getSerial() {
        return serial;
    }

    public void setSerial(String serial) {
        this.serial = serial;
    }

    public long getItemId() {
        return itemId;
    }

    public void setItemId(long itemId) {
        this.itemId = itemId;
    }

    public long getTechnicianId() {
        return technicianId;
    }

    public void setTechnicianId(long technicianId) {
        this.technicianId = technicianId;
    }

    public Integer getIdItWarehouseItem() {
        return idItWarehouseItem;
    }

    public void setIdItWarehouseItem(Integer idItWarehouseItem) {
        this.idItWarehouseItem = idItWarehouseItem;
    }

    public Integer getAttentionId() {
        return attentionId;
    }

    public void setAttentionId(Integer attentionId) {
        this.attentionId = attentionId;
    }

    public String getActivityType() {
        return activityType;
    }

    public void setActivityType(String activityType) {
        this.activityType = activityType;
    }

    public long getOrderTrabId() {
        return orderTrabId;
    }

    public void setOrderTrabId(long orderTrabId) {
        this.orderTrabId = orderTrabId;
    }

    public String getSelected() {
        return selected;
    }

    public void setSelected(String selected) {
        this.selected = selected;
    }
}
