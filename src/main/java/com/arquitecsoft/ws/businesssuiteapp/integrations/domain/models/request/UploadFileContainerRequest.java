package com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.request;

import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.Bucket;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.ContainerFile;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UploadFileContainerRequest {
    private ContainerFile containerFile;
    private Bucket bucket;
}
