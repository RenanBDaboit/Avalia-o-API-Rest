package br.com.avaliacao.api_telemetria.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Record do DTO de requisição do status de um motor para receber o status do usuário
 *
 * @param statusAtual Status do Motor
 */

public record MotorStatusUpdateDTO(
        @NotBlank(message = "O status atual é obrigatório")
        String statusAtual
) {
}
