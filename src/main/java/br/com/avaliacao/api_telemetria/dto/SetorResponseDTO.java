package br.com.avaliacao.api_telemetria.dto;


/**
 * Record do DTO de resposta do objeto Setor para mandar os dados de resposta para o usuário
 *
 * @param id ID do setor
 * @param nome Nome do setor
 * @param localizacao Localização do setor
 */

public record SetorResponseDTO(
        Integer id,
        String nome,
        String localizacao
) {
}
