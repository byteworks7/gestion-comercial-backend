package com.example.gestion.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI gestionComercialOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API SISTEMA DE GESTION COMERCIAL")
                        .description("Documentación de la API REST para gestión de productos")
                        .version("1.0"))
                .externalDocs(new ExternalDocumentation()
                        .description("Proyecto desarrollado con Spring Boot y SQL Server"));
    }
}