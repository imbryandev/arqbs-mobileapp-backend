package com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetReadingsByTechnicianRequest {
    String technicianId;
}
