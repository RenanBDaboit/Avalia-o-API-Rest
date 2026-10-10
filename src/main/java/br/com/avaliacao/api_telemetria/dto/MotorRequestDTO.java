package br.com.avaliacao.api_telemetria.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Record do DTO de requisição do objeto Motor para receber os dados do usuário
 *
 * @param setorId ID do setor
 * @param codigoAtivo Código do Ativo
 * @param fabricante Nome do fabricante
 * @param modelo Modelo do motor
 * @param potenciaKw Potência do motor
 * @param rpmNominal RPM nominal do motor
 * @param dataInstalacao Data da instalação do motor
 * @param statusAtual Status atual do motor
 */

public record MotorRequestDTO(
        Integer setorId,

        @NotBlank(message = "O código do ativo é obrigatório")
        @Size(max = 50, message = "O código do ativo deve ter no máximo 50 caracteres")
        String codigoAtivo,

        String fabricante,
        String modelo,

        @Positive(message = "A potência deve ser um valor positivo")
        BigDecimal potenciaKw,

        @Positive(message = "O RPM nominal deve ser um valor positivo")
        Integer rpmNominal,

        LocalDate dataInstalacao,
        String statusAtual
) {
}
