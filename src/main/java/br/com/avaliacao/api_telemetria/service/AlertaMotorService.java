package br.com.avaliacao.api_telemetria.service;

import br.com.avaliacao.api_telemetria.dto.AlertaRequestDTO;
import br.com.avaliacao.api_telemetria.dto.AlertaResolucaoDTO;
import br.com.avaliacao.api_telemetria.dto.AlertaResponseDTO;
import br.com.avaliacao.api_telemetria.entity.AlertaMotor;
import br.com.avaliacao.api_telemetria.entity.Motor;
import br.com.avaliacao.api_telemetria.mapper.AlertaMapper;
import br.com.avaliacao.api_telemetria.repository.AlertaMotorRepository;
import br.com.avaliacao.api_telemetria.repository.MotorRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Classe de alertas destinada para aplicar as regras de negócio e usar métodos do repository para modificar ou puxar dados
 * do banco, usando o mapper para fazer a conversão de DTO para objeto AlertaMotor e vice-versa
 */

@Service
public class AlertaMotorService {
    private final AlertaMotorRepository alertaRepository;
    private final MotorRepository motorRepository;
    private final AlertaMapper alertaMapper;

    public AlertaMotorService(AlertaMotorRepository alertaRepository, MotorRepository motorRepository, AlertaMapper alertaMapper) {
        this.alertaRepository = alertaRepository;
        this.motorRepository = motorRepository;
        this.alertaMapper = alertaMapper;
    }

    /**
     * Verifica se há um motor com o ID informado no DTO para então transformar o DTO de requisição para um
     * objeto AlertaMotor usando mapper, salva no baco de dados e retorna o alerta criado tranformado em um DTO de resposta
     *
     * @param dto DTO de requisição com os atributos para criar um alerta
     * @return DTO de resposta do alerta já criado e adicionado no banco
     */

    @Transactional
    public AlertaResponseDTO criar(AlertaRequestDTO dto) {
        Motor motor = motorRepository.findById(dto.motorId())
                .orElseThrow(() -> new EntityNotFoundException("Motor não encontrado para o ID: " + dto.motorId()));

        AlertaMotor alerta = alertaMapper.toEntity(dto, motor);
        return alertaMapper.toDTO(alertaRepository.save(alerta));
    }

    /**
     * Retorna todos os alertas cadastrados no banco em DTOs de resposta em um objeto Pageable
     *
     * @param pageable Objeto Pageable para receber todos os alertas
     * @return Objeto Page do tipo AlertaResponseDTO com os alertas
     */

    @Transactional(readOnly = true)
    public Page<AlertaResponseDTO> listarTodos(Pageable pageable) {
        return alertaRepository.findAll(pageable)
                .map(alertaMapper::toDTO);
    }

    /**
     * Retorna todos os alertas cadastrados no banco que possuem o mesmo status de resolução recebido como
     * parâmetro em DTOs de resposta em um objeto Pageable
     *
     * @param resolvido Status de resolução vindo da controller
     * @param pageable Objeto Pageable para receber todos os alertas
     * @return Objeto Page do tipo AlertaResponseDTO com os alertas
     */

    @Transactional(readOnly = true)
    public Page<AlertaResponseDTO> listarPorStatusResolucao(Boolean resolvido, Pageable pageable) {
        return alertaRepository.findByResolvidoOrderByDataAlertaDesc(resolvido, pageable)
                .map(alertaMapper::toDTO);
    }

    /**
     * Retorna todos os alertas cadastrados no banco que são do motor com ID indicado como parâmetro
     * em DTOs de resposta em um objeto Pageable
     *
     * @param motorId ID do motor para busca
     * @param pageable Objeto Pageable para receber todos os alertas
     * @return Objeto Page do tipo AlertaResponseDTO com os alertas
     */

    @Transactional(readOnly = true)
    public Page<AlertaResponseDTO> buscarPorMotor(Integer motorId, Pageable pageable) {
        if (!motorRepository.existsById(motorId)) {
            throw new EntityNotFoundException("Motor não encontrado para o ID: " + motorId);
        }
        return alertaRepository.findByMotorIdOrderByDataAlertaDesc(motorId, pageable)
                .map(alertaMapper::toDTO);
    }

    /**
     * Verifica se há o alerta indicado pelo ID como parâmetro, para então alterar o status de resolução
     * dele para o status recebido no DTO nos parâmetros e depois retornar um DTO de resposta do alerta atualizado
     *
     * @param id ID do alerta para atualizar o status
     * @param dto DTO do status para atualizar
     * @return DTO de resposta do alerta atualizado
     */

    @Transactional
    public AlertaResponseDTO atualizarStatusResolucao(Integer id, AlertaResolucaoDTO dto) {
        AlertaMotor alerta = alertaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Alerta não encontrado para o ID: " + id));

        alerta.setResolvido(dto.resolvido());
        return alertaMapper.toDTO(alertaRepository.save(alerta));
    }
}
