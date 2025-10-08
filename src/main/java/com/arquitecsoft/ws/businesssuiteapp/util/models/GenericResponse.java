package com.arquitecsoft.ws.businesssuiteapp.util.models;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GenericResponse {
    private int errorCode;
    private String errorMessage;
}
