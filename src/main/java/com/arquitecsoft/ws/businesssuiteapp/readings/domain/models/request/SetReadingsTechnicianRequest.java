package com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.request;

import com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.Reading;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SetReadingsTechnicianRequest {
    private Reading reading;
}
