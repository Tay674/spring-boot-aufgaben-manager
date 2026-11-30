package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;



@Configuration
public class OpenApiConfig {

@Bean
OpenAPI customOpenAPI() {
	
	return  new OpenAPI().info(new Info().title("Aufgaben-Manager REST API").version("1.6.0").description("RESTful API zur Verwaltung persönlicher Aufgaben und Kategorien inklusive Benutzer-Authentifizierung, Prioritäten, Fälligkeitsdaten sowie kombinierter Filter- und Blätterfunktion."));
}
	
}
