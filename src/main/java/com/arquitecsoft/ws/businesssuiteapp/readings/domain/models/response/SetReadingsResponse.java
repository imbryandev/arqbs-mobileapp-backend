package com.arquitecsoft.ws.businesssuiteapp.readings.domain.models.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SetReadingsResponse {
    private int errorCode;
    private String errorMessage;
    private long readingId;
}
