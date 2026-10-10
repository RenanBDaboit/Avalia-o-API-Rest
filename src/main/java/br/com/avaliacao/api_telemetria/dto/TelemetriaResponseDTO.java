package br.com.avaliacao.api_telemetria.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Record do DTO de resposta do objeto HistoricoTelemetria para mandar os dados de resposta para o usuário
 *
 * @param id ID da telemetria
 * @param motorId ID do motor
 * @param dataHora Data e hora da medição
 * @param temperaturaCarcaca Temperatura da carcaça no momento da medição
 * @param rpmAtual RPM medido
 * @param vibracaoGlobal vibração medida
 */

public record TelemetriaResponseDTO(
        Long id,
        Integer motorId,
        LocalDateTime dataHora,
        BigDecimal temperaturaCarcaca,
        Integer rpmAtual,
        BigDecimal vibracaoGlobal
) {
}
