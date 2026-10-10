package br.com.avaliacao.api_telemetria.controller;

import br.com.avaliacao.api_telemetria.dto.MotorRequestDTO;
import br.com.avaliacao.api_telemetria.dto.MotorResponseDTO;
import br.com.avaliacao.api_telemetria.dto.MotorStatusUpdateDTO;
import br.com.avaliacao.api_telemetria.entity.Motor;
import br.com.avaliacao.api_telemetria.service.MotorService;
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
        name = "MotorController",
        description = "Gerencia os motores pelos endpoints"
)
@RestController
@RequestMapping("api/v1/motores")
public class MotorController {

    private final MotorService motorService;

    public MotorController(MotorService motorService) {
        this.motorService = motorService;
    }

    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Criou com sucesso o motor"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Erro na validação dos atributos inseridos no body"
            )
    })
    @Operation(
            summary = "Criar motor",
            description = "Cria um motor com setor definido pelo ID, código do ativo, fabricante, modelo, " +
                    "potência em Kw, rpm nominal, data de instalação e status, todos definidos no body"
    )
    @PostMapping
    public ResponseEntity<MotorResponseDTO> criar(@RequestBody @Valid MotorRequestDTO motorRequestDTO) {
        MotorResponseDTO motorResponseDTO = motorService.criar(motorRequestDTO);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(motorResponseDTO.id())
                .toUri();

        return ResponseEntity.created(uri).body(motorResponseDTO);
    }

    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Listado com sucesso todos os motores cadastrados"
            )
    })
    @Operation(
            summary = "Listar todos os motores",
            description = "Lista todos os motores cadastrados separados em páginas contendo 10 registros cada ordenadas pelo modelo"
    )
    @GetMapping
    public Page<MotorResponseDTO> listarTodos(@PageableDefault(size = 10, sort = "modelo", direction = Sort.Direction.ASC) Pageable pageable){
        return motorService.listarTodos(pageable);
    }

    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Motor especificado encontrado com sucesso"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Não foi possível encontrar motor com ID especificado"
            )
    })
    @Operation(
            summary = "Buscar motor pelo ID",
            description = "Busca um motor específico pelo ID definido na URI"
    )
    @GetMapping("/{id}")
    public ResponseEntity<MotorResponseDTO> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(motorService.buscarPorId(id));
    }

    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Motor com código especificado encontrado com sucesso"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Não foi possível encontrar motor com código especificado"
            )
    })
    @Operation(
            summary = "Buscar motores pelo código do ativo",
            description = "Busca um motor específco pelo código do ativo definido nos parâmetros da URI"
    )
    @GetMapping("/codigo")
    public ResponseEntity<MotorResponseDTO> buscarPorCodigoAtivo(@RequestParam String codigoAtivo) {
        return ResponseEntity.ok(motorService.buscarPorCodigoAtivo(codigoAtivo));
    }

    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Motor especificado atualizado com sucesso"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Erro na validação dos atributos inseridos no body"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Não foi possível encontrar motor com ID especificado"
            )
    })
    @Operation(
            summary = "Atualizar motor",
            description = "Atualiza todos os atributos de um motor pelo ID definido na URI, todos os atributos para atualizar são definidos no body"
    )
    @PutMapping("/{id}")
    public ResponseEntity<MotorResponseDTO> atualizar(@PathVariable Integer id, @RequestBody @Valid MotorRequestDTO motorRequestDTO){
        return ResponseEntity.ok(motorService.atualizar(id, motorRequestDTO));
    }

    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Status do motor especificado atualizado com sucesso"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Erro na validação do status inseridos no body"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Não foi possível encontrar motor com ID especificado"
            )
    })
    @Operation(
            summary = "Atualizar status do motor",
            description = "Atualiza o status de um motor específico a partir do ID definido na URI"
    )
    @PatchMapping("/{id}")
    public ResponseEntity<MotorResponseDTO> atualizarStatus(@PathVariable Integer id, @RequestBody @Valid MotorStatusUpdateDTO motorStatusUpdateDTO){
        return ResponseEntity.ok(motorService.atualizarStatus(id, motorStatusUpdateDTO));
    }
}
