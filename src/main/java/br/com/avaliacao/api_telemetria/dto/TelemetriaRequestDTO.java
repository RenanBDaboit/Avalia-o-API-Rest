package br.com.avaliacao.api_telemetria.dto;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * Record do DTO de requisição do objeto HistoricoTelemetria para receber os dados do usuário
 *
 * @param motorId ID do motor
 * @param temperaturaCarcaca Temperatura da carcaça no momento da medição
 * @param rpmAtual RPM medido
 * @param vibracaoGlobal vibração medida
 */

public record TelemetriaRequestDTO(
        @NotNull(message = "O ID do motor é obrigatório")
        Integer motorId,

        @NotNull(message = "A temperatura é obrigatória")
        BigDecimal temperaturaCarcaca,

        @NotNull(message = "O RPM é obrigatório")
        Integer rpmAtual,

        @NotNull(message = "A vibração é obrigatória")
        BigDecimal vibracaoGlobal
) {
}
