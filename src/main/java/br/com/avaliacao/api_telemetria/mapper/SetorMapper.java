package br.com.avaliacao.api_telemetria.mapper;

import br.com.avaliacao.api_telemetria.dto.SetorRequestDTO;
import br.com.avaliacao.api_telemetria.dto.SetorResponseDTO;
import br.com.avaliacao.api_telemetria.entity.Setor;
import org.springframework.stereotype.Component;

/**
 * Classe responsável pela conversão de DTO de requisição para objeto Setor e de
 * objeto Setor para DTO de resposta
 */

@Component
public class SetorMapper {

    /**
     * Converte DTO de requisição para objeto Setor
     *
     * @param dto DTO de requisição
     * @return Objeto Setor
     */

    public Setor toEntity(SetorRequestDTO dto) {
        if (dto == null) {
            return null;
        }

        return Setor.builder()
                .nome(dto.nome())
                .localizacao(dto.localizacao())
                .build();
    }

    /**
     * Converte um objeto Setor para um DTO de resposta
     *
     * @param entity Objeto Setor
     * @return DTO de resposta
     */

    public SetorResponseDTO toDTO(Setor entity) {
        if (entity == null) {
            return null;
        }

        return new SetorResponseDTO(
                entity.getId(),
                entity.getNome(),
                entity.getLocalizacao()
        );
}}
