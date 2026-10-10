package br.com.avaliacao.api_telemetria.controller;

import br.com.avaliacao.api_telemetria.dto.SetorRequestDTO;
import br.com.avaliacao.api_telemetria.dto.SetorResponseDTO;
import br.com.avaliacao.api_telemetria.service.SetorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@Tag(
        name = "SetorController",
        description = "Gerencia os setores pelos endpoints"
)
@RestController
@RequestMapping("/api/v1/setores")
public class SetorController {

    private final SetorService setorService;

    public SetorController(SetorService setorService) {
        this.setorService = setorService;
    }

    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Criou com sucesso o setor"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Erro na validação dos atributos inseridos no body"
            )
    })
    @Operation(
            summary = "Criar setor",
            description = "Cria setor contendo nome e localização definidos no body"
    )
    @PostMapping
    public ResponseEntity<SetorResponseDTO> criar(@RequestBody @Valid SetorRequestDTO setorRequestDTO) {
        SetorResponseDTO setorResponseDTO = setorService.criar(setorRequestDTO);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(setorResponseDTO.id())
                .toUri();

        return ResponseEntity.created(uri).body(setorResponseDTO);
    }

    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Listado com sucesso todos os setores cadastrados"
            )
    })
    @Operation(
            summary = "Listar todos os setores",
            description = "Lista todos os setores cadastrados separados em páginas contendo 10 registros cada ordenadas pelo nome"
    )
    @GetMapping
    public Page<SetorResponseDTO> listarTodos(@PageableDefault(size = 10, sort = "nome", direction = Sort.Direction.ASC) Pageable pageable){
        return setorService.listarTodos(pageable);
    }

    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Setor especificado encontrado com sucesso"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Não foi possível encontrar setor com ID especificado"
            )
    })
    @Operation(
            summary = "Buscar setor por ID",
            description = "Busca um setor específico pelo ID definido na URI"
    )
    @GetMapping("/{id}")
    public ResponseEntity<SetorResponseDTO> buscarPorId(@PathVariable Integer id){
        return ResponseEntity.ok(setorService.buscarPorId(id));
    }

    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Setor especificado atualizado com sucesso"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Erro na validação dos atributos inseridos no body"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Não foi possível encontrar setor com ID especificado"
            )
    })
    @Operation(
            summary = "Atualizar setor",
            description = "Atualiza todos os atributos de um setor pelo ID definido na URI"
    )
    @PutMapping("/{id}")
    public ResponseEntity<SetorResponseDTO> atualizar(@PathVariable Integer id, @RequestBody @Valid SetorRequestDTO setorRequestDTO){
        return ResponseEntity.ok(setorService.atualizar(id, setorRequestDTO));
    }
}
