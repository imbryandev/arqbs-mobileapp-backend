package com.arquitecsoft.ws.businesssuiteapp.parameters.infrastructure.config;

import com.arquitecsoft.ws.businesssuiteapp.parameters.application.services.ParametersService;
import com.arquitecsoft.ws.businesssuiteapp.parameters.application.usecases.GetParameterUseCaseImp;
import com.arquitecsoft.ws.businesssuiteapp.parameters.domain.ports.out.GetParameterOutport;
import com.arquitecsoft.ws.businesssuiteapp.parameters.infrastructure.adapters.GetParameterAdapter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ParametersConfig {

    @Bean
    public ParametersService parametersService(GetParameterOutport getParameterOutport){
        return new ParametersService(
                new GetParameterUseCaseImp(getParameterOutport)
        );
    }

    @Bean
    public GetParameterOutport getParameterOutport(){
        return new GetParameterAdapter();
    }
}
