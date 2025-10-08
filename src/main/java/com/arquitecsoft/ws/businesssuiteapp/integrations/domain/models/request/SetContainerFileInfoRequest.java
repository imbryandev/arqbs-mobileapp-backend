package com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SetContainerFileInfoRequest {
    private Long identity;
    private Integer identityType;
    private String fileName;
    private String url;
    private String checkSum;
    private Integer bucketId;
}
