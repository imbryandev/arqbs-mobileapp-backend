package com.arquitecsoft.ws.businesssuiteapp.readings.infrastructure.config;

import com.arquitecsoft.ws.businesssuiteapp.readings.application.services.ReadingService;
import com.arquitecsoft.ws.businesssuiteapp.readings.application.usecases.GetReadingsTechnicianUseCaseImp;
import com.arquitecsoft.ws.businesssuiteapp.readings.application.usecases.SetReadingsTechnicianUseCaseImp;
import com.arquitecsoft.ws.businesssuiteapp.readings.application.usecases.UploadReadingPhotosBucketUseCaseImp;
import com.arquitecsoft.ws.businesssuiteapp.readings.application.usecases.ValidateReadingsSyncUseCaseImp;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.ports.out.GetReadingsTechnicianOutport;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.ports.out.SetReadingsTechnicianOutport;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.ports.out.UploadReadingPhotosBucketOutport;
import com.arquitecsoft.ws.businesssuiteapp.readings.domain.ports.out.ValidateReadingsSyncOutport;
import com.arquitecsoft.ws.businesssuiteapp.readings.infrastructure.adapters.GetReadingsTechnicianAdapter;
import com.arquitecsoft.ws.businesssuiteapp.readings.infrastructure.adapters.SetReadingsTechnicianAdapter;
import com.arquitecsoft.ws.businesssuiteapp.readings.infrastructure.adapters.UploadReadingPhotosBucketAdapter;
import com.arquitecsoft.ws.businesssuiteapp.readings.infrastructure.adapters.ValidateReadingsSyncAdapter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

@Configuration
public class ReadingConfig {
    @Bean
    public ReadingService readingService(
            GetReadingsTechnicianOutport getReadingsTechnicianOutport,
            SetReadingsTechnicianOutport setReadingsTechnicianOutport,
            UploadReadingPhotosBucketOutport uploadReadingPhotosBucketOutport,
            ValidateReadingsSyncOutport validateReadingsSyncOutport
    ){
        return new ReadingService(
            new GetReadingsTechnicianUseCaseImp(getReadingsTechnicianOutport),
            new SetReadingsTechnicianUseCaseImp(setReadingsTechnicianOutport),
            new UploadReadingPhotosBucketUseCaseImp(uploadReadingPhotosBucketOutport),
            new ValidateReadingsSyncUseCaseImp(validateReadingsSyncOutport)
        );
    }

    @Bean
    public GetReadingsTechnicianOutport getReadingsTechnicianOutport(){
        return new GetReadingsTechnicianAdapter();
    }

    @Bean
    public SetReadingsTechnicianOutport setReadingsTechnicianOutport(){
        return new SetReadingsTechnicianAdapter();
    }

    @Bean
    public UploadReadingPhotosBucketOutport uploadReadingPhotosBucketOutport(){
        return new UploadReadingPhotosBucketAdapter();
    }

    @Bean
    public ValidateReadingsSyncOutport validateReadingsSyncOutport(){
        return new ValidateReadingsSyncAdapter();
    }
}
