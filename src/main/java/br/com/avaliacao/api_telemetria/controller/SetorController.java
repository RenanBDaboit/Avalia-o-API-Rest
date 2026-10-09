package br.com.avaliacao.api_telemetria.controller;

import br.com.avaliacao.api_telemetria.dto.SetorRequestDTO;
import br.com.avaliacao.api_telemetria.dto.SetorResponseDTO;
import br.com.avaliacao.api_telemetria.entity.Setor;
import br.com.avaliacao.api_telemetria.service.SetorService;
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
@RequestMapping("/api/v1/setores")
public class SetorController {

    private final SetorService setorService;

    public SetorController(SetorService setorService) {
        this.setorService = setorService;
    }

    @Tag(
            name = "Criar setor",
            description = "Cria setor contendo nome e localização definidos no body"
    )
    @Operation(
            method = "POST"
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

    @Tag(
            name = "Listar todos os setores",
            description = "Lista"
    )
    @GetMapping
    public Page<SetorResponseDTO> listarTodos(@PageableDefault(size = 10, sort = "nome", direction = Sort.Direction.ASC) Pageable pageable){
        return setorService.listarTodos(pageable);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SetorResponseDTO> buscarPorId(@PathVariable Integer id){
        return ResponseEntity.ok(setorService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SetorResponseDTO> atualizar(@PathVariable Integer id, @RequestBody @Valid SetorRequestDTO setorRequestDTO){
        return ResponseEntity.ok(setorService.atualizar(id, setorRequestDTO));
    }
}
