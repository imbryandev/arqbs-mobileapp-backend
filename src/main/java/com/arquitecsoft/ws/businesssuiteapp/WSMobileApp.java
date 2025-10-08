package com.arquitecsoft.ws.businesssuiteapp;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@SpringBootApplication
@EnableScheduling
@EnableWebSecurity
public class WSMobileApp {
	private static final Logger LOG = LogManager.getLogger(WSMobileApp.class);
	public static void main(String[] args) {
		SpringApplication.run(WSMobileApp.class, args);
		LOG.info("WSMobileApp running");
	}

	@Bean
	public SecurityFilterChain webSecurity(HttpSecurity http) throws Exception {
		http
				.authorizeHttpRequests((authz) -> authz
//						.requestMatchers("/configurations/orders/**").authenticated()
						.anyRequest().permitAll()
				)
				.httpBasic(withDefaults())
				.cors(AbstractHttpConfigurer::disable)
				.csrf(AbstractHttpConfigurer::disable);
		return http.build();
	}
}
