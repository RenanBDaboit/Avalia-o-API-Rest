package br.com.avaliacao.api_telemetria.controller;

import br.com.avaliacao.api_telemetria.dto.TelemetriaRequestDTO;
import br.com.avaliacao.api_telemetria.dto.TelemetriaResponseDTO;
import br.com.avaliacao.api_telemetria.service.TelemetriaService;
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
        name = "TelemetriaController",
        description = "Gerencia as telemetrias pelos endpoints"
)
@RestController
@RequestMapping("/api/v1/telemetrias")
public class TelemetriaController {

    private final TelemetriaService telemetriaService;

    public TelemetriaController(TelemetriaService telemetriaService) {
        this.telemetriaService = telemetriaService;
    }

    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Listado com sucesso todos as telemetrias cadastradas"
            )
    })
    @Operation(
            summary = "Listar todas as telemetrias",
            description = "Lista todas as telemetrias separados em páginas contendo 10 registros cada ordenadas pela data e hora da telemetria"
    )
    @GetMapping
    public Page<TelemetriaResponseDTO> listarTodos(@PageableDefault(size = 10, sort = "dataHora", direction = Sort.Direction.DESC) Pageable pageable){
        return telemetriaService.listarTodos(pageable);
    }

    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Telemetria especificada encontrada com sucesso"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Não foi possível encontrar telemetria com ID especificado"
            )
    })
    @Operation(
            summary = "Buscar telemetria pelo ID",
            description = "Busca as telemetrias pelo ID definido na URI"
    )
    @GetMapping("/{id}")
    public ResponseEntity<TelemetriaResponseDTO> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(telemetriaService.buscarPorId(id));
    }

    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Telemetrias do motor especificado encontradas com sucesso"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Não foi possível encontrar motor com ID especificado"
            )
    })
    @Operation(
            summary = "Listar telemetrias por motor",
            description = "Lista todas as telemetrias de um motor específico definido pelo ID dele nos parâmetros da URI separados em páginas contendo 10 registros cada ordenadas pela data e hora da telemetria"
    )
    @GetMapping("/motor/{motorId}")
    public Page<TelemetriaResponseDTO> listarPorMotor(@PathVariable Integer motorId, @PageableDefault(size = 10, sort = "dataHora", direction = Sort.Direction.DESC) Pageable pageable){
        return telemetriaService.buscarPorMotor(motorId, pageable);
    }

    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Criou telemetria com sucesso"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Erro na validação dos atributos inseridos no body"
            )
    })
    @Operation(
            summary = "Registrar telemetria",
            description = "Registra uma nova telemetria de um motor específico contendo o ID do motor, temperatura da carcaça, " +
                    "rpm no momento e a vibração definidos no body"
    )
    @PostMapping
    public ResponseEntity<TelemetriaResponseDTO> registrar(@RequestBody @Valid TelemetriaRequestDTO telemetriaRequestDTO){
        TelemetriaResponseDTO telemetriaResponseDTO = telemetriaService.registrar(telemetriaRequestDTO);

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(telemetriaResponseDTO.id())
                .toUri();

        return ResponseEntity.created(uri).body(telemetriaResponseDTO);
    }

}
