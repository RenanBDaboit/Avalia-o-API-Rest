package br.com.avaliacao.api_telemetria.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenConfig {
    @Bean
    public OpenAPI OpenConfigAPI() {
        return new OpenAPI().info(new Info().title("API de Telemetria de Motores").description("API que monitora e gerencia motores"));
    }
}
