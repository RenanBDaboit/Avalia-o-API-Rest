package br.com.avaliacao.api_telemetria.service;

import br.com.avaliacao.api_telemetria.dto.TelemetriaRequestDTO;
import br.com.avaliacao.api_telemetria.dto.TelemetriaResponseDTO;
import br.com.avaliacao.api_telemetria.entity.HistoricoTelemetria;
import br.com.avaliacao.api_telemetria.entity.Motor;
import br.com.avaliacao.api_telemetria.mapper.TelemetriaMapper;
import br.com.avaliacao.api_telemetria.repository.HistoricoTelemetriaRepository;
import br.com.avaliacao.api_telemetria.repository.MotorRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Classe de histórico de telemetrias destinada para aplicar as regras de negócio e usar métodos do repository para modificar ou puxar dados
 * do banco, usando o mapper para fazer a conversão de DTO para objeto HistoricoTelemetria e vice-versa
 */

@Service
public class TelemetriaService {
    private final HistoricoTelemetriaRepository telemetriaRepository;
    private final MotorRepository motorRepository;
    private final TelemetriaMapper telemetriaMapper;

    public TelemetriaService(HistoricoTelemetriaRepository telemetriaRepository, MotorRepository motorRepository, TelemetriaMapper telemetriaMapper) {
        this.telemetriaRepository = telemetriaRepository;
        this.motorRepository = motorRepository;
        this.telemetriaMapper = telemetriaMapper;
    }

    /**
     * Verifica se há um motor com o ID informado no DTO para então transformar o DTO de requisição para um
     * objeto HistoricoTelemetria usando mapper, salva no baco de dados e retorna a telemetria criada tranformado em um DTO de resposta
     *
     * @param dto DTO de requisição com os atributos para criar uma telemetria
     * @return DTO de resposta da telemetria já criada e adicionado no banco
     */

    @Transactional
    public TelemetriaResponseDTO registrar(TelemetriaRequestDTO dto) {
        Motor motor = motorRepository.findById(dto.motorId())
                .orElseThrow(() -> new EntityNotFoundException("Motor não encontrado com ID: " + dto.motorId()));

        HistoricoTelemetria telemetria = telemetriaMapper.toEntity(dto, motor);
        HistoricoTelemetria salva = telemetriaRepository.save(telemetria);

        return telemetriaMapper.toDTO(salva);
    }



    /**
     * Retorna todos os alertas cadastrados no banco em DTOs de resposta em um objeto Pageable
     *
     * @param pageable Objeto Pageable para receber todos os alertas
     * @return Objeto Page do tipo AlertaResponseDTO com os alertas
     */

    /**
     * Retorna todos as telemetrias cadastradas no banco em DTOs de resposta em um objeto Pageable
     *
     * @param pageable Objeto Pageable para receber todos as telemetrias
     * @return Objeto Page do tipo TelemetriaResponseDTO com as telemetrias
     */

    @Transactional(readOnly = true)
    public Page<TelemetriaResponseDTO> listarTodos(Pageable pageable) {
        return telemetriaRepository.findAll(pageable)
                .map(telemetriaMapper::toDTO);
    }

    /**
     * Retorna a telemetria cadastrada no banco com ID indicado como parâmetro em um DTO de resposta
     *
     * @param id ID da telemetria para busca
     * @return DTO de resposta da telemetria encontrada
     */

    @Transactional(readOnly = true)
    public TelemetriaResponseDTO buscarPorId(Long id) {
        return telemetriaRepository.findById(id)
                .map(telemetriaMapper::toDTO)
                .orElseThrow(() -> new EntityNotFoundException("Registro de telemetria não encontrado para o ID: " + id));
    }

    /**
     * Retorna a telemetria cadastrada no banco com ID indicado como parâmetro em um DTO de resposta
     *
     * @param id ID da telemetria para busca
     * @return DTO de resposta da telemetria encontrada
     */

    /**
     * Retorna as telemetrias cadastradas no banco do motor especificado pelo ID indicado como parâmetro em um DTO de resposta
     *
     * @param motorId ID do motor para busca
     * @param pageable Objeto Pageable para receber todos as telemetrias
     * @return Objeto Page do tipo TelemetriaResponseDTO com as telemetrias
     */

    @Transactional(readOnly = true)
    public Page<TelemetriaResponseDTO> buscarPorMotor(Integer motorId, Pageable pageable) {
        if (!motorRepository.existsById(motorId)) {
            throw new EntityNotFoundException("Motor não encontrado com ID: " + motorId);
        }
        return telemetriaRepository.findByMotorIdOrderByDataHoraDesc(motorId, pageable)
                .map(telemetriaMapper::toDTO);
    }
}
