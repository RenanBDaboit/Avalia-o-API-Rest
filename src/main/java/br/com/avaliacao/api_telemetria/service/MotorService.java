package br.com.avaliacao.api_telemetria.service;

import br.com.avaliacao.api_telemetria.dto.MotorRequestDTO;
import br.com.avaliacao.api_telemetria.dto.MotorResponseDTO;
import br.com.avaliacao.api_telemetria.dto.MotorStatusUpdateDTO;
import br.com.avaliacao.api_telemetria.entity.Motor;
import br.com.avaliacao.api_telemetria.entity.Setor;
import br.com.avaliacao.api_telemetria.mapper.MotorMapper;
import br.com.avaliacao.api_telemetria.repository.MotorRepository;
import br.com.avaliacao.api_telemetria.repository.SetorRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Classe de motores destinada para aplicar as regras de negócio e usar métodos do repository para modificar ou puxar dados
 * do banco, usando o mapper para fazer a conversão de DTO para objeto Motor e vice-versa
 */

@Service
public class MotorService {
    private final MotorRepository motorRepository;
    private final SetorRepository setorRepository;
    private final MotorMapper motorMapper;

    public MotorService(MotorRepository motorRepository, SetorRepository setorRepository, MotorMapper motorMapper) {
        this.motorRepository = motorRepository;
        this.setorRepository = setorRepository;
        this.motorMapper = motorMapper;
    }

    /**
     * Verifica se há um motor e um setor com os IDs informados no DTO para então transformar o DTO de requisição para um
     * objeto Motor usando mapper, salva no baco de dados e retorna o motor criado tranformado em um DTO de resposta
     *
     * @param dto DTO de requisição com os atributos para criar um motor
     * @return DTO de resposta do motor já criado e adicionado no banco
     */

    @Transactional
    public MotorResponseDTO criar(MotorRequestDTO dto) {
        if (motorRepository.existsByCodigoAtivo(dto.codigoAtivo())) {
            throw new IllegalArgumentException("Já existe um motor cadastrado com o código do ativo: " + dto.codigoAtivo());
        }

        Setor setor = buscarSetorSeInformado(dto.setorId());
        Motor motor = motorMapper.toEntity(dto, setor);

        return motorMapper.toDTO(motorRepository.save(motor));
    }

    /**
     * Retorna todos os motores cadastrados no banco em DTOs de resposta em um objeto Pageable
     *
     * @param pageable Objeto Pageable para receber todos os motores
     * @return Objeto Page do tipo MotorResponseDTO com os motores
     */

    @Transactional(readOnly = true)
    public Page<MotorResponseDTO> listarTodos(Pageable pageable) {
        return motorRepository.findAll(pageable)
                .map(motorMapper::toDTO);
    }

    /**
     * Retorna o motor cadastrado no banco com ID indicado como parâmetro em um DTO de resposta
     *
     * @param id ID do motor para busca
     * @return DTO de resposta do motor encontrado
     */

    @Transactional(readOnly = true)
    public MotorResponseDTO buscarPorId(Integer id) {
        return motorRepository.findById(id)
                .map(motorMapper::toDTO)
                .orElseThrow(() -> new EntityNotFoundException("Motor não encontrado para o ID: " + id));
    }

    /**
     * Retorna o motor cadastrado no banco com código do ativo indicado como parâmetro em um DTO de resposta
     *
     * @param codigoAtivo Código do ativo para busca
     * @return DTO de resposta do motor encontrado
     */

    @Transactional(readOnly = true)
    public MotorResponseDTO buscarPorCodigoAtivo(String codigoAtivo) {
        return motorRepository.findByCodigoAtivo(codigoAtivo)
                .map(motorMapper::toDTO)
                .orElseThrow(() -> new EntityNotFoundException("Motor não encontrado para o código: " + codigoAtivo));
    }

    /**
     * Verifica se há o motor indicado pelo ID nos parâmetros, para então alterar os atributos
     * dele para os atributos recebidos no DTO nos parâmetros e depois retornar um DTO de resposta do motor atualizado
     *
     * @param id ID do motor para atualizar
     * @param dto DTO dos atributos para atualizar
     * @return DTO de resposta do motor atualizado
     */

    @Transactional
    public MotorResponseDTO atualizar(Integer id, MotorRequestDTO dto) {
        Motor motor = motorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Motor não encontrado para o ID: " + id));

        if (motorRepository.existsByCodigoAtivoAndIdNot(dto.codigoAtivo(), id)) {
            throw new IllegalArgumentException("O código de ativo informado já está em uso por outro motor.");
        }

        Setor setor = buscarSetorSeInformado(dto.setorId());

        motor.setSetor(setor);
        motor.setCodigoAtivo(dto.codigoAtivo());
        motor.setFabricante(dto.fabricante());
        motor.setModelo(dto.modelo());
        motor.setPotenciaKw(dto.potenciaKw());
        motor.setRpmNominal(dto.rpmNominal());
        motor.setDataInstalacao(dto.dataInstalacao());
        if (dto.statusAtual() != null) {
            motor.setStatusAtual(dto.statusAtual());
        }

        return motorMapper.toDTO(motorRepository.save(motor));
    }

    /**
     * Verifica se há o motor indicado pelo ID como parâmetro, para então alterar o status
     * dele para o status recebido no DTO nos parâmetros e depois retornar um DTO de resposta do motor atualizado
     *
     * @param id ID do motor para atualizar o status
     * @param dto DTO do status para atualizar
     * @return DTO de resposta do motor atualizado
     */

    @Transactional
    public MotorResponseDTO atualizarStatus(Integer id, MotorStatusUpdateDTO dto) {
        Motor motor = motorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Motor não encontrado para o ID: " + id));

        motor.setStatusAtual(dto.statusAtual());
        return motorMapper.toDTO(motorRepository.save(motor));
    }

    /**
     * Busca o setor pelo ID como parâmetro e retorna ele para métodos que utilizam ele
     *
     * @param setorId ID do setor para busca
     * @return Setor encontrado
     */

    private Setor buscarSetorSeInformado(Integer setorId) {
        if (setorId == null) {
            return null;
        }
        return setorRepository.findById(setorId)
                .orElseThrow(() -> new EntityNotFoundException("Setor não encontrado para o ID: " + setorId));
    }
}
