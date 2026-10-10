package br.com.avaliacao.api_telemetria.controller;

import br.com.avaliacao.api_telemetria.dto.AlertaRequestDTO;
import br.com.avaliacao.api_telemetria.dto.AlertaResolucaoDTO;
import br.com.avaliacao.api_telemetria.dto.AlertaResponseDTO;
import br.com.avaliacao.api_telemetria.service.AlertaMotorService;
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
        name = "AlertaMotorController",
        description = "Gerencia os alertas dos motores pelos endpoints"
)
@RestController
@RequestMapping("/api/v1/alertas")
public class AlertaMotorController {

    private final AlertaMotorService alertaMotorService;

    public AlertaMotorController(AlertaMotorService alertaMotorService) {
        this.alertaMotorService = alertaMotorService;
    }

    // Criar um novo alerta para um motor.

    @Operation(
            summary = "Criar alerta de um motor",
            description = "Cria um alerta a partir de um motor identificado pelo ID, tipo de anomalia, criticidade e descrição, todos definido no body"
    )
    @ApiResponses( value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Criou com sucesso o alerta"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Erro na validação dos atributos inseridos no body"
            )
    })
    @PostMapping
    public ResponseEntity<AlertaResponseDTO> criar(@RequestBody @Valid AlertaRequestDTO alertaRequestDTO) {
        AlertaResponseDTO alertaResponseDTO = alertaMotorService.criar(alertaRequestDTO);

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(alertaResponseDTO.id())
                .toUri();

        return ResponseEntity.created(uri).body(alertaResponseDTO);
    }


    //Listar alertas com paginação.

    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Listou com sucesso todos os alertas"
            )
    })
    @Operation(
            summary = "Listar alertas com paginação",
            description = "Lista todos os alertas cadastrados separados em páginas com 10 registros cada ordenados pela data do alerta"
    )
    @GetMapping
    public Page<AlertaResponseDTO> listarTodos(@PageableDefault(size = 10, sort = "dataAlerta", direction = Sort.Direction.DESC) Pageable pageable) {
        return alertaMotorService.listarTodos(pageable);
    }

    //Buscar histórico de alertas de um motor específico.

    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Listou com sucesso todos os alertas do motor especificado"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Não foi possível encontrar um motor com o ID especificado"
            )
    })
    @Operation(
            summary = "Buscar alertas por motor",
            description = "Busca os alertas cadastrados a partir do id de um motor específico definido na URI " +
                    "separados em páginas com 10 registros cada ordenados pela data do alerta"
    )
    @GetMapping("/motor/{motorId}")
    public Page<AlertaResponseDTO> buscarPorMotor(@PathVariable Integer motorId, @PageableDefault(size = 10, sort = "dataAlerta", direction = Sort.Direction.DESC) Pageable pageable) {
        return alertaMotorService.buscarPorMotor(motorId, pageable);
    }

    //Atualizar o status de resolução de um alerta (ex: marcar como resolvido/não resolvido).

    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Atualizou com sucesso o status de resolução do alerta especificado"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Não foi possível achar o alerta com o ID especificado para atualizar se status"
            )
    })
    @Operation(
            summary = "Atualizar status de resolução de um alerta",
            description = "Atualiza o status de resolução de um alerta pelo ID do alerta e o status definido no body"
    )
    @PatchMapping("/{id}")
    public ResponseEntity<AlertaResponseDTO> atualizarStatusResolucao(@PathVariable Integer id, @RequestBody @Valid AlertaResolucaoDTO alertaResolucaoDTO) {
        return ResponseEntity.ok(alertaMotorService.atualizarStatusResolucao(id, alertaResolucaoDTO));
    }
}
