package br.com.fiap.api_aquaroute.controllers;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.fiap.api_aquaroute.dto.alerta.AlertaCreateRequest;
import br.com.fiap.api_aquaroute.dto.alerta.AlertaMapper;
import br.com.fiap.api_aquaroute.dto.alerta.AlertaResponse;
import br.com.fiap.api_aquaroute.dto.alerta.AlertaUpdateRequest;
import br.com.fiap.api_aquaroute.model.Alerta;
import br.com.fiap.api_aquaroute.services.AlertaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;


@RestController
@RequestMapping("/api/v2/alertas")
@Tag(name = "Alertas", description = "Gerenciamento de alertas fluviais")
public class AlertaController {
     @Autowired
    private AlertaService service;

    @Autowired
    private AlertaMapper mapper;

    @PostMapping
    @Operation(summary = "Cadastrar alerta")
    public AlertaResponse create(@RequestBody AlertaCreateRequest request) {

        Alerta alerta = mapper.toModel(request);

        alerta = service.createOrUpdate(alerta);

        return mapper.toDto(alerta);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar alerta por ID")
    public AlertaResponse findById(@PathVariable Long id) {

        Alerta alerta = service.findById(id).orElseThrow();

        return mapper.toDto(alerta);
    }

    @GetMapping
    @Operation(summary = "Listar alertas")
    public List<AlertaResponse> findAll() {

        return service.findAll()
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar alerta")
    public AlertaResponse update(
            @PathVariable Long id,
            @RequestBody AlertaUpdateRequest request) {

        Alerta alerta = mapper.toModel(id, request);

        alerta = service.createOrUpdate(alerta);

        return mapper.toDto(alerta);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir alerta")
    public void deleteById(@PathVariable Long id) {
        service.deleteById(id);
    }
}
