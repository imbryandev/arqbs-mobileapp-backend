package com.arquitecsoft.ws.businesssuiteapp.orders.infrastructure.config;

import com.arquitecsoft.ws.businesssuiteapp.integrations.application.services.IntegrationsService;
import com.arquitecsoft.ws.businesssuiteapp.orders.application.services.OrderService;
import com.arquitecsoft.ws.businesssuiteapp.orders.application.usecases.GetOrdersTechnicianUseCaseImp;
import com.arquitecsoft.ws.businesssuiteapp.orders.application.usecases.SetOrdersTechnicianUseCaseImp;
import com.arquitecsoft.ws.businesssuiteapp.orders.application.usecases.UploadOrderPhotosBucketUseCaseImp;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.ports.out.GetCausalTypeOutport;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.ports.out.GetOrdersTechnicianOutport;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.ports.out.SetOrdersTechnicianOutport;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.infrastructure.adapters.GetCausalTypeAdapter;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.ports.out.UploadOrderPhotosBucketOutport;
import com.arquitecsoft.ws.businesssuiteapp.orders.infrastructure.adapters.GetOrdersTechnicianAdapter;
import com.arquitecsoft.ws.businesssuiteapp.orders.infrastructure.adapters.SetOrdersTechnicianAdapter;
import com.arquitecsoft.ws.businesssuiteapp.orders.infrastructure.adapters.UploadOrderPhotosBucketAdapter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
public class OrderConfig {
    static final String TAG = OrderConfig.class.getSimpleName();

    @Bean
    public OrderService orderService(
            GetOrdersTechnicianOutport getOrdersTechnicianOutport,
            SetOrdersTechnicianOutport setOrdersTechnicianOutport,
            UploadOrderPhotosBucketOutport uploadOrderPhotosBucketOutport
    ) {
        return new OrderService(
                new GetOrdersTechnicianUseCaseImp(getOrdersTechnicianOutport),
                new SetOrdersTechnicianUseCaseImp(setOrdersTechnicianOutport),
                new UploadOrderPhotosBucketUseCaseImp(uploadOrderPhotosBucketOutport)
        );
    }

    @Bean
    public GetOrdersTechnicianOutport getOrdersTechnicianOutport() {
        return new GetOrdersTechnicianAdapter();
    }

    @Bean
    public SetOrdersTechnicianOutport setOrdersTechnicianOutport() {
        return new SetOrdersTechnicianAdapter();
    }

    @Bean
    public UploadOrderPhotosBucketOutport uploadOrderPhotosBucketOutport(IntegrationsService integrationsService) {
        return new UploadOrderPhotosBucketAdapter(integrationsService);
    }
}
