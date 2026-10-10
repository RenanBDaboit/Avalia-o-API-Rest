package br.com.avaliacao.api_telemetria.mapper;

import br.com.avaliacao.api_telemetria.dto.AlertaRequestDTO;
import br.com.avaliacao.api_telemetria.dto.AlertaResponseDTO;
import br.com.avaliacao.api_telemetria.entity.AlertaMotor;
import br.com.avaliacao.api_telemetria.entity.Motor;
import org.springframework.stereotype.Component;

/**
 * Classe responsável pela conversão de DTO de requisição para objeto AlertaMotor e de
 * objeto AlertaMotor para DTO de resposta
 */

@Component
public class AlertaMapper {

    /**
     * Converte DTO de requisição para objeto AlertaMotor
     *
     * @param dto DTO de requisição
     * @param motor Motor do alerta
     * @return Objeto AlertaMotor
     */

    public AlertaMotor toEntity(AlertaRequestDTO dto, Motor motor) {
        if (dto == null) {
            return null;
        }

        return AlertaMotor.builder()
                .motor(motor)
                .tipoAnomalia(dto.tipoAnomalia())
                .criticidade(dto.criticidade())
                .descricao(dto.descricao())
                .build();
    }

    /**
     * Converte um objeto AlertaMotor para um DTO de resposta
     *
     * @param entity Objeto AlertaMotor
     * @return DTO de resposta
     */

    public AlertaResponseDTO toDTO(AlertaMotor entity) {
        if (entity == null) {
            return null;
        }

        Integer motorId = entity.getMotor() != null ? entity.getMotor().getId() : null;
        String codigoAtivo = entity.getMotor() != null ? entity.getMotor().getCodigoAtivo() : null;

        return new AlertaResponseDTO(
                entity.getId(),
                motorId,
                codigoAtivo,
                entity.getDataAlerta(),
                entity.getTipoAnomalia(),
                entity.getCriticidade(),
                entity.getDescricao(),
                entity.getResolvido()
        );
    }
}
