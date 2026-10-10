package br.com.avaliacao.api_telemetria.dto;

import java.time.LocalDateTime;

/**
 * Record do DTO de resposta do objeto AlertaMotor para mandar os dados de resposta para o usuário
 *
 * @param id ID do alerta
 * @param motorId ID do motor
 * @param codigoAtivoMotor Código do motor
 * @param dataAlerta Data da criação do alerta
 * @param tipoAnomalia Tipo da anomalia
 * @param criticidade Criticidade do alerta
 * @param descricao Descrição do alerta
 * @param resolvido Status de resolução do alera
 */

public record AlertaResponseDTO(
        Integer id,
        Integer motorId,
        String codigoAtivoMotor,
        LocalDateTime dataAlerta,
        String tipoAnomalia,
        String criticidade,
        String descricao,
        Boolean resolvido
) {
}
