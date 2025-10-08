package com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Bucket {
    private int bucketId;
    private String description;
    private String compartment;
    private String creationDate;
    private String bucketName;
    private String region;
    private String expirationHours;
    private String bucketNamespace;
    private String serviceBucketUrl;
    private String type; // 1 => BUCKETS OCI, 2 => RUTA ON PREMISE, EL WS ENVÍA EL ARCHIVO AL SERVICIO DE BUCKETS O LO GUARDA FISICAMENTE EN EL HOST DEL WEBLOGIC (CAMPO COMPARTMENT)
    private String environment;
}
