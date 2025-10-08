package com.arquitecsoft.ws.businesssuiteapp.integrations.domain.ports.out;

import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.Bucket;

public interface GetBucketOutport {
    Bucket getBucket() throws Exception;
}
