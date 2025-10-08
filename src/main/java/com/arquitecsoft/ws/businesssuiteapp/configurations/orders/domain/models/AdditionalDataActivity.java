package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AdditionalDataActivity {
    private long additionalActivityDataId;
    private long dataGroupId;
    private String dataType;
    private String description;
    private long quantity;
    private String orderId;
    private String activityId;
    private String stringValue;
    private long otGroupId;
    private String lov;
    private String flgCausalActivity;
    private double length;
    private String detail;
    private String mandatory;
    private String multiRegistry;
    private long groupId;

    public boolean isNUMBER(){
        if("NUMBER".equalsIgnoreCase(this.dataType)){
            return true;
        }else{
            return false;
        }
    }
}
