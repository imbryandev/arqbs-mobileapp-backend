package com.arquitecsoft.ws.businesssuiteapp.configurations.orders.infrastructure.config;

import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.application.services.OrdersConfigurationsService;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.application.usecases.*;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out.*;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.infrastructure.adapters.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
public class OrdersConfigurationsConfig {
    @Bean
    public OrdersConfigurationsService ordersConfigurationsService(
            GetCausalTypeOutport getCausalTypeOutport,
            GetCausalActivityOutport getCausalActivityOutport,
            GetItemsByActivityOutport getItemsByActivityOutport,
            GetItemsByTechnicianOutport getItemsByTechnicianOutport,
            GetItemsByAttentionTechnicianOutport getItemsByAttentionTechnicianOutport,
            GetSerialsByItemWarehouseTechnicianOutport getSerialsByItemWarehouseTechnicianOutport,
            GetSerialsByItemWarehouseTechnicianAttentionOutport getSerialsByItemWarehouseTechnicianAttentionOutport,
            GetWarehousesByActivityOutport getWarehousesByActivityOutport,
            GetAdditionalDataByActivityOutport getAdditionalDataByActivityOutport,
            GetAdditionalDataByOrderOutport getAdditionalDataByOrderOutport,
            GetItemsAdditionalDataOutport getItemsAdditionalDataOutport,
            GetTransactChangeOutport getTransactChangeOutport,
            GetAdditionalItemsByActivityOutport getAdditionalItemsByActivityOutport,
            GetOrderActivitiesOutport getOrderActivitiesOutport
    ){
        return new OrdersConfigurationsService(
                new GetCausalTypeUseCaseImp(getCausalTypeOutport),
                new GetCausalActivityUseCaseImp(getCausalActivityOutport),
                new GetItemsByActivityUseCaseImp(getItemsByActivityOutport),
                new GetItemsByTechnicianUseCaseImp(getItemsByTechnicianOutport),
                new GetItemsByAttentionTechnicianUseCaseImp(getItemsByAttentionTechnicianOutport),
                new GetSerialsByItemWarehouseTechnicianUseCaseImp(getSerialsByItemWarehouseTechnicianOutport),
                new GetSerialsByItemWarehouseTechnicianAttentionUseCaseImp(getSerialsByItemWarehouseTechnicianAttentionOutport),
                new GetWarehousesByActivityUseCaseImp(getWarehousesByActivityOutport),
                new GetAdditionalDataByActivityUseCaseImp(getAdditionalDataByActivityOutport),
                new GetAdditionalDataByOrderUseCaseImp(getAdditionalDataByOrderOutport),
                new GetItemsAdditionalDataUseCaseImp(getItemsAdditionalDataOutport),
                new GetTransactChangeUseCaseImp(getTransactChangeOutport),
                new GetAdditionalItemsByActivityUseCaseImp(getAdditionalItemsByActivityOutport),
                new GetOrderActivitiesUseCaseImp(getOrderActivitiesOutport)
        );
    }

    @Bean
    public GetCausalTypeOutport getCausalTypeOutport(){
        return new GetCausalTypeAdapter();
    }

    @Bean
    public GetCausalActivityOutport getCausalActivityOutport(){
        return new GetCausalActivityAdapter();
    }

    @Bean
    public GetItemsByActivityOutport getItemsByActivityOutport(){
        return new GetItemsByActivityAdapter();
    }

    @Bean
    public GetItemsByTechnicianOutport getItemsByTechnicianOutport(){
        return new GetItemsByTechnicianAdapter();
    }

    @Bean
    public GetItemsByAttentionTechnicianOutport getItemsByAttentionTechnicianOutport(){
        return new GetItemsByAttentionTechnicianAdapter();
    }

    @Bean
    public GetSerialsByItemWarehouseTechnicianOutport getSerialsByItemWarehouseTechnicianOutport(){
        return new GetSerialsByItemWarehouseTechnicianAdapter();
    }

    @Bean
    public GetSerialsByItemWarehouseTechnicianAttentionOutport getSerialsByItemWarehouseTechnicianAttentionOutport(){
        return new GetSerialsByItemWarehouseTechnicianAttentionAdapter();
    }

    @Bean
    public GetWarehousesByActivityOutport getWarehousesByActivityOutport(){
        return new GetWarehousesByActivityAdapter();
    }

    @Bean
    public GetAdditionalDataByActivityOutport getAdditionalDataByActivityOutport(){
        return new GetAdditionalDataByActivityAdapter();
    }

    @Bean
    public GetAdditionalDataByOrderOutport getAdditionalDataByOrderOutport(){
        return new GetAdditionalDataByOrderAdapter();
    }

    @Bean
    public GetItemsAdditionalDataOutport getItemsAdditionalDataOutport(){
        return new GetItemsAdditionalDataAdapter();
    }

    @Bean
    public GetTransactChangeOutport getTransactChangeOutport(){
        return new GetTransactChangeAdapter();
    }

    @Bean
    public GetAdditionalItemsByActivityOutport getAdditionalItemsByActivityOutport(){
        return new GetAdditionalItemsByActivityAdapter();
    }

    @Bean
    public GetOrderActivitiesOutport getOrderActivitiesOutport(){
        return new GetOrderActivitiesAdapter();
    }
}
