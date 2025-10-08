package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models;

import java.util.ArrayList;

public class ActivityItem {
        public long activityItemId;
        public String description;
        public long quantity;
        public String transactChange;
        public long costValue;
        public long saleValue;
        public long itemId;
        public String orderTrabId;
        public String activityId;
        private String activityType;
        public String technicianId;
        private long attentionId;
        public long warehouseId;
        public long companyId;
        public long conceptId;
        public String noCharge;
        public String serialized;
        public long totalQuantity;
        private ArrayList<SerialItem> itemSerialList;

        public ActivityItem() {
        }

        public ActivityItem(long activityItemId, String description, long quantity, String transactChange, long costValue, long saleValue, long itemId, String orderTrabId, String activityId, String activityType, String technicianId, long attentionId, long warehouseId, long companyId, long conceptId, String noCharge, String serialized, long totalQuantity, ArrayList<SerialItem> itemSerialList) {
                this.activityItemId = activityItemId;
                this.description = description;
                this.quantity = quantity;
                this.transactChange = transactChange;
                this.costValue = costValue;
                this.saleValue = saleValue;
                this.itemId = itemId;
                this.orderTrabId = orderTrabId;
                this.activityId = activityId;
                this.activityType = activityType;
                this.technicianId = technicianId;
                this.attentionId = attentionId;
                this.warehouseId = warehouseId;
                this.companyId = companyId;
                this.conceptId = conceptId;
                this.noCharge = noCharge;
                this.serialized = serialized;
                this.totalQuantity = totalQuantity;
                this.itemSerialList = itemSerialList;
        }

        public long getActivityItemId() {
                return activityItemId;
        }

        public void setActivityItemId(long activityItemId) {
                this.activityItemId = activityItemId;
        }

        public String getDescription() {
                return description;
        }

        public void setDescription(String description) {
                this.description = description;
        }

        public long getQuantity() {
                return quantity;
        }

        public void setQuantity(long quantity) {
                this.quantity = quantity;
        }

        public String getTransactChange() {
                return transactChange;
        }

        public void setTransactChange(String transactChange) {
                this.transactChange = transactChange;
        }

        public long getCostValue() {
                return costValue;
        }

        public void setCostValue(long costValue) {
                this.costValue = costValue;
        }

        public long getSaleValue() {
                return saleValue;
        }

        public void setSaleValue(long saleValue) {
                this.saleValue = saleValue;
        }

        public long getItemId() {
                return itemId;
        }

        public void setItemId(long itemId) {
                this.itemId = itemId;
        }

        public String getOrderTrabId() {
                return orderTrabId;
        }

        public void setOrderTrabId(String orderTrabId) {
                this.orderTrabId = orderTrabId;
        }

        public String getActivityId() {
                return activityId;
        }

        public void setActivityId(String activityId) {
                this.activityId = activityId;
        }

        public String getActivityType() {
                return activityType;
        }

        public void setActivityType(String activityType) {
                this.activityType = activityType;
        }

        public String getTechnicianId() {
                return technicianId;
        }

        public void setTechnicianId(String technicianId) {
                this.technicianId = technicianId;
        }

        public long getAttentionId() {
                return attentionId;
        }

        public void setAttentionId(long attentionId) {
                this.attentionId = attentionId;
        }

        public long getWarehouseId() {
                return warehouseId;
        }

        public void setWarehouseId(long warehouseId) {
                this.warehouseId = warehouseId;
        }

        public long getCompanyId() {
                return companyId;
        }

        public void setCompanyId(long companyId) {
                this.companyId = companyId;
        }

        public long getConceptId() {
                return conceptId;
        }

        public void setConceptId(long conceptId) {
                this.conceptId = conceptId;
        }

        public String getNoCharge() {
                return noCharge;
        }

        public void setNoCharge(String noCharge) {
                this.noCharge = noCharge;
        }

        public String getSerialized() {
                return serialized;
        }

        public void setSerialized(String serialized) {
                this.serialized = serialized;
        }

        public long getTotalQuantity() {
                return totalQuantity;
        }

        public void setTotalQuantity(long totalQuantity) {
                this.totalQuantity = totalQuantity;
        }

        public ArrayList<SerialItem> getItemSerialList() {
                return itemSerialList;
        }

        public void setItemSerialList(ArrayList<SerialItem> itemSerialList) {
                this.itemSerialList = itemSerialList;
        }
}
