package br.com.avaliacao.api_telemetria.dto;

import jakarta.validation.constraints.NotNull;

/**
 * Record do DTO de requisição do status de resolução de um alerta para receber o status do usuário
 *
 * @param resolvido Status de resolução do alerta
 */

public record AlertaResolucaoDTO(
        @NotNull(message = "O status de resolução é obrigatório")
        Boolean resolvido
) {
}
