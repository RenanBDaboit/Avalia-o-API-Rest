package br.com.avaliacao.api_telemetria.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Record do DTO de resposta do objeto Motor para mandar os dados de resposta para o usuário
 *
 * @param id ID do Motor
 * @param setorId ID do setor
 * @param setorNome Nome do setor
 * @param codigoAtivo Código do Ativo
 * @param fabricante Nome do fabricante
 * @param modelo Modelo do motor
 * @param potenciaKw Potência do motor
 * @param rpmNominal RPM nominal do motor
 * @param dataInstalacao Data da instalação do motor
 * @param statusAtual Status atual do motor
 */

public record MotorResponseDTO(
        Integer id,
        Integer setorId,
        String setorNome,
        String codigoAtivo,
        String fabricante,
        String modelo,
        BigDecimal potenciaKw,
        Integer rpmNominal,
        LocalDate dataInstalacao,
        String statusAtual
) {
}
