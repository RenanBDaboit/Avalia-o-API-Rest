package br.com.avaliacao.api_telemetria.service;

import br.com.avaliacao.api_telemetria.dto.SetorRequestDTO;
import br.com.avaliacao.api_telemetria.dto.SetorResponseDTO;
import br.com.avaliacao.api_telemetria.entity.Setor;
import br.com.avaliacao.api_telemetria.mapper.SetorMapper;
import br.com.avaliacao.api_telemetria.repository.SetorRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Classe de setores destinada para aplicar as regras de negócio e usar métodos do repository para modificar ou puxar dados
 * do banco, usando o mapper para fazer a conversão de DTO para objeto Setor e vice-versa
 */

@Service
public class SetorService {
    private final SetorRepository setorRepository;
    private final SetorMapper setorMapper;

    public SetorService(SetorRepository setorRepository, SetorMapper setorMapper) {
        this.setorRepository = setorRepository;
        this.setorMapper = setorMapper;
    }

    /**
     * Verifica se há um setor com mesmo nome informado no DTO para então transformar o DTO de requisição para um
     * objeto Setor usando mapper, salva no baco de dados e retorna o setor criado tranformado em um DTO de resposta
     *
     * @param dto DTO de requisição com os atributos para criar um setor
     * @return DTO de resposta do setor já criado e adicionado no banco
     */

    @Transactional
    public SetorResponseDTO criar(SetorRequestDTO dto) {
        if (setorRepository.existsByNomeIgnoreCase(dto.nome())) {
            throw new IllegalArgumentException("Já existe um setor cadastrado com o nome: " + dto.nome());
        }

        Setor setor = setorMapper.toEntity(dto);
        return setorMapper.toDTO(setorRepository.save(setor));
    }

    /**
     * Retorna todos os setores cadastrados no banco em DTOs de resposta em um objeto Pageable
     *
     * @param pageable Objeto Pageable para receber todos os setores
     * @return Objeto Page do tipo SetorResponseDTO com os setores
     */

    @Transactional(readOnly = true)
    public Page<SetorResponseDTO> listarTodos(Pageable pageable) {
        return setorRepository.findAll(pageable)
                .map(setorMapper::toDTO);
    }

    /**
     * Retorna o setor cadastrado no banco com ID indicado como parâmetro em um DTO de resposta
     *
     * @param id ID do setor para busca
     * @return DTO de resposta do setor encontrado
     */

    @Transactional(readOnly = true)
    public SetorResponseDTO buscarPorId(Integer id) {
        return setorRepository.findById(id)
                .map(setorMapper::toDTO)
                .orElseThrow(() -> new EntityNotFoundException("Setor não encontrado para o ID: " + id));
    }

    /**
     * Verifica se há o setor indicado pelo ID nos parâmetros, para então alterar os atributos
     * dele para os atributos recebidos no DTO nos parâmetros e depois retornar um DTO de resposta do setor atualizado
     *
     * @param id ID do setor para atualizar
     * @param dto DTO dos atributos para atualizar
     * @return DTO de resposta do setor atualizado
     */

    @Transactional
    public SetorResponseDTO atualizar(Integer id, SetorRequestDTO dto) {
        Setor setor = setorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Setor não encontrado para o ID: " + id));

        if (setorRepository.existsByNomeIgnoreCaseAndIdNot(dto.nome(), id)) {
            throw new IllegalArgumentException("Já existe outro setor cadastrado com o nome: " + dto.nome());
        }

        setor.setNome(dto.nome());
        setor.setLocalizacao(dto.localizacao());

        return setorMapper.toDTO(setorRepository.save(setor));
    }
}
