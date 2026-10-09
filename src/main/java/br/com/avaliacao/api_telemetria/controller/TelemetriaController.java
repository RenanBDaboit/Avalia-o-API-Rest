package br.com.avaliacao.api_telemetria.controller;

import br.com.avaliacao.api_telemetria.dto.TelemetriaRequestDTO;
import br.com.avaliacao.api_telemetria.dto.TelemetriaResponseDTO;
import br.com.avaliacao.api_telemetria.service.TelemetriaService;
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
@RequestMapping("/api/v1/telemetrias")
public class TelemetriaController {

    private final TelemetriaService telemetriaService;

    public TelemetriaController(TelemetriaService telemetriaService) {
        this.telemetriaService = telemetriaService;
    }

    @GetMapping
    public Page<TelemetriaResponseDTO> listarTodos(@PageableDefault(size = 10, sort = "dataHora", direction = Sort.Direction.ASC) Pageable pageable){
        return telemetriaService.listarTodos(pageable);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TelemetriaResponseDTO> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(telemetriaService.buscarPorId(id));
    }

    @GetMapping("?motorId={motorId}")
    public Page<TelemetriaResponseDTO> listarPorMotor(@RequestParam Integer motorId, @PageableDefault(size = 10, sort = "motorId", direction = Sort.Direction.ASC) Pageable pageable){
        return telemetriaService.buscarPorMotor(motorId, pageable);
    }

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
