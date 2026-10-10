package br.com.avaliacao.api_telemetria.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * Record do DTO de resposta de um erro
 *
 * @param timestamp Data e hora do erro
 * @param status Status HTTP do erro
 * @param error Mensagem do erro
 * @param message Mensagem personalizada do erro
 * @param fieldErrors Local do erro
 */

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorResponseDTO(
        LocalDateTime timestamp,
        Integer status,
        String error,
        String message,
        Map<String, String> fieldErrors
) {
    public ErrorResponseDTO(Integer status, String error, String message) {
        this(LocalDateTime.now(), status, error, message, null);
    }

    public ErrorResponseDTO(Integer status, String error, String message, Map<String, String> fieldErrors) {
        this(LocalDateTime.now(), status, error, message, fieldErrors);
    }
}
