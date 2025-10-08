package com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ValidateReadingsSyncRequest {
    private String periodId;
    private String technicianId;
}
