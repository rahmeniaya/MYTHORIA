package com.example.player_service.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI playerOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Player Service API")
                        .version("1.0")
                        .description("API REST de gestion des joueurs"));
    }
}