package br.com.avaliacao.api_telemetria.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

public class OpenConfig {

    public OpenConfig() {
        OpenAPI openAPI = new OpenAPI().info(new Info().title("API de Telemetria de Motores").description("API que monitora e gerencia motores"));
    }
}
