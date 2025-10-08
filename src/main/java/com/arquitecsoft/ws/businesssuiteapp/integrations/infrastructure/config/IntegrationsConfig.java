package com.arquitecsoft.ws.businesssuiteapp.integrations.infrastructure.config;

import com.arquitecsoft.ws.businesssuiteapp.integrations.application.services.IntegrationsService;
import com.arquitecsoft.ws.businesssuiteapp.integrations.application.usecases.*;
import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.ports.out.*;
import com.arquitecsoft.ws.businesssuiteapp.integrations.infrastructure.adapters.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class IntegrationsConfig {
    @Bean
    public IntegrationsService integrationService(
            GetBucketOutport getBucketOutport,
            UploadFileContainerOutport uploadFileContainerOutport,
            SetContainerFileInfoOutport setContainerFileInfoOutport,
            SendLogAppOutport sendLogAppOutport
    ){
        return new IntegrationsService(
            new GetBucketUseCaseImp(getBucketOutport),
            new SetContainerFileUseCaseImp(uploadFileContainerOutport),
            new SetContainerFileInfoUseCaseImp(setContainerFileInfoOutport),
            new SendLogAppUseCaseImp(sendLogAppOutport)
        );
    }

    @Bean
    public GetBucketOutport getBucketOutport(){
        return new GetBucketAdapter();
    }

    @Bean
    public UploadFileContainerOutport uploadFileContainerOutport(){
        return new UploadFileContainerAdapter();
    }

    @Bean
    public SetContainerFileInfoOutport setContainerFileInfoOutport(){
        return new SetContainerFileInfoAdapter();
    }

    @Bean
    public SendLogAppOutport sendLogAppOutport(){
        return new SendLogAppAdapter();
    }
}
