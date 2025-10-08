package com.arquitecsoft.ws.businesssuiteapp.configurations.readings.infrastructure.config;

import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.application.services.ReadingsConfigurationsService;
import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.application.usecases.*;
import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.domain.ports.out.*;
import com.arquitecsoft.ws.businesssuiteapp.configurations.readings.infrastructure.adapters.*;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
public class ReadingsConfigurationsConfig {
    @Bean
    public ReadingsConfigurationsService readingsConfigurationsService(
            GetCriticsOutport getCriticsOutport,
            GetObservationsOutport getObservationsOutport,
            GetNoveltiesOutport getNoveltiesOutport
    ){
        return new ReadingsConfigurationsService(
                new GetCriticsUseCaseImp(getCriticsOutport),
                new GetObservationsUseCaseImp(getObservationsOutport),
                new GetNoveltiesUseCaseImp(getNoveltiesOutport)
        );
    }

    @Bean
    public GetCriticsOutport getCriticsOutport(){
        return new GetCriticsAdapter();
    }

    @Bean
    public GetObservationsOutport getObservationsOutport(){
        return new GetObservationsAdapter();
    }

    @Bean
    public GetNoveltiesOutport getNoveltiesOutport(){
        return new GetNoveltiesAdapter();
    }
}
