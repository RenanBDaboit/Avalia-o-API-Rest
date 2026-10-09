package br.com.avaliacao.api_telemetria.controller;

import br.com.avaliacao.api_telemetria.dto.MotorRequestDTO;
import br.com.avaliacao.api_telemetria.dto.MotorResponseDTO;
import br.com.avaliacao.api_telemetria.dto.MotorStatusUpdateDTO;
import br.com.avaliacao.api_telemetria.entity.Motor;
import br.com.avaliacao.api_telemetria.service.MotorService;
import io.swagger.v3.oas.annotations.Operation;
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

@RestController
@RequestMapping("api/v1/motores")
public class MotorController {

    private final MotorService motorService;

    public MotorController(MotorService motorService) {
        this.motorService = motorService;
    }

    @Tag(
            name = "Criar motor",
            description = "Cria um motor com setor definido pelo ID, código, fabricante, modelo, " +
                    "potência em Kw, rpm nominal, data de instalação e status, todos definidos no body"
    )
    @Operation(
            method = "POST"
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

    @Tag(
            name = "Listar todos os motores",
            description = "Lista todos os motores cadastrados separados em páginas contendo 10 registros cadas ordenadas pelo modelo"
    )
    @Operation(
            method = "GET"
    )
    @GetMapping
    public Page<MotorResponseDTO> listarTodos(@PageableDefault(size = 10, sort = "modelo", direction = Sort.Direction.ASC) Pageable pageable){
        return motorService.listarTodos(pageable);
    }

    @Tag(
            name = "Buscar motor pelo ID",
            description = "Busca um motor específico pelo ID definido na URI"
    )
    @Operation(
            method = "GET"
    )
    @GetMapping("/{id}")
    public ResponseEntity<MotorResponseDTO> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(motorService.buscarPorId(id));
    }

    @Tag(
            name = "Buscar motores pelo código do ativo",
            description = "Busca um motor específco pelo código do ativo definido nos parâmetros da URI"
    )
    @Operation(
            method = "GET"
    )
    @GetMapping("?codigoAtivo={codigoAtivo}")
    public ResponseEntity<MotorResponseDTO> buscarPorCodigoAtivo(@RequestParam String codigoAtivo) {
        return ResponseEntity.ok(motorService.buscarPorCodigoAtivo(codigoAtivo));
    }

    @Tag(
            name = "Atualizar motor",
            description = "Atualiza todos os atributos de um motor pelo ID definido na URI, todos os atributos para atualizar são definidos no body"
    )
    @Operation(
            method = "PUT"
    )
    @PutMapping("/{id}")
    public ResponseEntity<MotorResponseDTO> atualizar(@PathVariable Integer id, @RequestBody @Valid MotorRequestDTO motorRequestDTO){
        return ResponseEntity.ok(motorService.atualizar(id, motorRequestDTO));
    }

    @Tag(
            name = "Atualizar status do motor",
            description = "Atualiza o status de um motor específico a partir do ID definido na URI"
    )
    @Operation(
            method = "PATCH"
    )
    @PatchMapping("/{id}")
    public ResponseEntity<MotorResponseDTO> atualizarStatus(@PathVariable Integer id, @RequestBody @Valid MotorStatusUpdateDTO motorStatusUpdateDTO){
        return ResponseEntity.ok(motorService.atualizarStatus(id, motorStatusUpdateDTO));
    }
}
