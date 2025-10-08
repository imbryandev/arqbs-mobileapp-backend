package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.application.services;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.*;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.request.*;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.in.*;

import java.util.List;

public class OrdersConfigurationsService implements
        GetCausalTypeUseCase,
        GetCausalActivityUseCase,
        GetItemsByActivityUseCase,
        GetItemsByTechnicianUseCase,
        GetItemsByAttentionTechnicianUseCase,
        GetSerialsByItemWarehouseTechnicianUseCase,
        GetSerialsByItemWarehouseTechnicianAttentionUseCase,
        GetWarehousesByActivityUseCase,
        GetAdditionalDataByActivityUseCase,
        GetAdditionalDataByOrderUseCase,
        GetItemsAdditionalDataUseCase,
        GetTransactChangeUseCase,
        GetAdditionalItemsByActivityUseCase,
        GetOrderActivitiesUseCase
{
    private final GetCausalTypeUseCase getCausalTypeUseCase;
    private final GetCausalActivityUseCase getCausalActivityUseCase;
    private final GetItemsByActivityUseCase getItemsByActivityUseCase;
    private final GetItemsByTechnicianUseCase getItemsByTechnicianUseCase;
    private final GetItemsByAttentionTechnicianUseCase getItemsByAttentionTechnicianUseCase;
    private final GetSerialsByItemWarehouseTechnicianUseCase getSerialsByItemWarehouseTechnicianUseCase;
    private final GetSerialsByItemWarehouseTechnicianAttentionUseCase getSerialsByItemWarehouseTechnicianAttentionUseCase;
    private final GetWarehousesByActivityUseCase getWarehousesByActivityUseCase;
    private final GetAdditionalDataByActivityUseCase getAdditionalDataByActivityUseCase;
    private final GetAdditionalDataByOrderUseCase getAdditionalDataByOrderUseCase;
    private final GetItemsAdditionalDataUseCase getItemsAdditionalDataUseCase;
    private final GetTransactChangeUseCase getTransactChangeUseCase;
    private final GetAdditionalItemsByActivityUseCase getAdditionalItemsByActivityUseCase;
    private final GetOrderActivitiesUseCase getOrderActivitiesUseCase;

    public OrdersConfigurationsService(
            GetCausalTypeUseCase getCausalTypeUseCase,
            GetCausalActivityUseCase getCausalActivityUseCase,
            GetItemsByActivityUseCase getItemsByActivityUseCase,
            GetItemsByTechnicianUseCase getItemsByTechnicianUseCase,
            GetItemsByAttentionTechnicianUseCase getItemsByAttentionTechnicianUseCase,
            GetSerialsByItemWarehouseTechnicianUseCase getSerialsByItemWarehouseTechnicianUseCase,
            GetSerialsByItemWarehouseTechnicianAttentionUseCase getSerialsByItemWarehouseTechnicianAttentionUseCase,
            GetWarehousesByActivityUseCase getWarehousesByActivityUseCase,
            GetAdditionalDataByActivityUseCase getAdditionalDataByActivityUseCase,
            GetAdditionalDataByOrderUseCase getAdditionalDataByOrderUseCase,
            GetItemsAdditionalDataUseCase getItemsAdditionalDataUseCase,
            GetTransactChangeUseCase getTransactChangeUseCase,
            GetAdditionalItemsByActivityUseCase getAdditionalItemsByActivityUseCase,
            GetOrderActivitiesUseCase getOrderActivitiesUseCase
    ) {
        this.getCausalTypeUseCase = getCausalTypeUseCase;
        this.getCausalActivityUseCase = getCausalActivityUseCase;
        this.getItemsByActivityUseCase = getItemsByActivityUseCase;
        this.getItemsByTechnicianUseCase = getItemsByTechnicianUseCase;
        this.getItemsByAttentionTechnicianUseCase = getItemsByAttentionTechnicianUseCase;
        this.getSerialsByItemWarehouseTechnicianUseCase = getSerialsByItemWarehouseTechnicianUseCase;
        this.getSerialsByItemWarehouseTechnicianAttentionUseCase = getSerialsByItemWarehouseTechnicianAttentionUseCase;
        this.getWarehousesByActivityUseCase = getWarehousesByActivityUseCase;
        this.getAdditionalDataByActivityUseCase = getAdditionalDataByActivityUseCase;
        this.getAdditionalDataByOrderUseCase = getAdditionalDataByOrderUseCase;
        this.getItemsAdditionalDataUseCase = getItemsAdditionalDataUseCase;
        this.getTransactChangeUseCase = getTransactChangeUseCase;
        this.getAdditionalItemsByActivityUseCase = getAdditionalItemsByActivityUseCase;
        this.getOrderActivitiesUseCase = getOrderActivitiesUseCase;
    }

    public List<CausalType> getCausalType() throws Exception {
        return getCausalTypeUseCase.getCausalType();
    }

    public List<CausalActivity> getCausalActivity(GetCausalActivityRequest request) throws Exception {
        return getCausalActivityUseCase.getCausalActivity(request);
    }

    public List<ActivityItem> getItemsByActivity(GetItemsByActivityRequest request) throws Exception {
        return getItemsByActivityUseCase.getItemsByActivity(request);
    }

    public List<ActivityItem> getItemsByTechnician(GetItemsByTechnicianRequest request) throws Exception {
        return getItemsByTechnicianUseCase.getItemsByTechnician(request);
    }

    public List<ActivityItem> getItemsByAttentionTechnician(GetItemsByAttentionTechnicianRequest request) throws Exception {
        return getItemsByAttentionTechnicianUseCase.getItemsByAttentionTechnician(request);
    }

    public List<SerialItem> getSerialsByItemWarehouseTechnician(GetSerialsByItemWarehouseTechnicianRequest request) throws Exception{
        return getSerialsByItemWarehouseTechnicianUseCase.getSerialsByItemWarehouseTechnician(request);
    }

    public List<SerialItem> getSerialsByItemWarehouseTechnicianAttention(GetSerialsByItemWarehouseTechnicianAttentionRequest request) throws Exception {
        return getSerialsByItemWarehouseTechnicianAttentionUseCase.getSerialsByItemWarehouseTechnicianAttention(request);
    }

    public List<WarehouseItem> getWarehousesByActivity(GetWarehousesByActivityRequest request) throws Exception {
        return getWarehousesByActivityUseCase.getWarehousesByActivity(request);
    }

    public List<AdditionalDataActivity> getAdditionalDataByActivity(GetAdditionalDataByActivityRequest request) throws Exception {
        return getAdditionalDataByActivityUseCase.getAdditionalDataByActivity(request);
    }

    public List<AdditionalDataOrder> getAdditionalDataByOrder() throws Exception {
        return getAdditionalDataByOrderUseCase.getAdditionalDataByOrder();
    }

    public List<AdditionalDataItem> getItemsAdditionalData(GetItemsAdditionalDataRequest request) throws Exception {
        return getItemsAdditionalDataUseCase.getItemsAdditionalData(request);
    }

    public List<TransactChange> getTransactChange(GetTransactChangeRequest request) throws Exception {
        return getTransactChangeUseCase.getTransactChange(request);
    }

    public List<ActivityItem> getAdditionalItemsByActivity(GetAdditionalItemsByActivityRequest request) throws Exception {
        return getAdditionalItemsByActivityUseCase.getAdditionalItemsByActivity(request);
    }

    public List<ActivityOrder> getOrderActivities() throws Exception {
        return getOrderActivitiesUseCase.getOrderActivities();
    }
}
