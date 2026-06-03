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

import br.com.fiap.api_aquaroute.dto.rota.RotaCreateRequest;
import br.com.fiap.api_aquaroute.dto.rota.RotaMapper;
import br.com.fiap.api_aquaroute.dto.rota.RotaResponse;
import br.com.fiap.api_aquaroute.dto.rota.RotaUpdateRequest;
import br.com.fiap.api_aquaroute.model.Rota;
import br.com.fiap.api_aquaroute.services.RotaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;



@RestController
@RequestMapping ("/api/v2/rotas")
@Tag(name = "Rotas", description = "Gerenciamento de rotas fluviais")
public class RotaController {
    
    @Autowired
    private RotaService service;

    @Autowired
    private RotaMapper mapper;

    @PostMapping
    @Operation(summary = "Cadastrar rota")
    public RotaResponse create(@RequestBody RotaCreateRequest request) {

        Rota rota = mapper.toModel(request);

        rota = service.createOrUpdate(rota);

        return mapper.toDto(rota);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar rota por ID")
    public RotaResponse findById(@PathVariable Long id) {

        Rota rota = service.findById(id).orElseThrow();

        return mapper.toDto(rota);
    }

    @GetMapping
    @Operation(summary = "Listar rotas")
    public List <RotaResponse> findAll() {

        return service.findAll()
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar rota")
    public RotaResponse update(
            @PathVariable Long id,
            @RequestBody RotaUpdateRequest request) {

        Rota rota = mapper.toModel(id, request);

        rota = service.createOrUpdate(rota);

        return mapper.toDto(rota);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir rota")
    public void deleteById(@PathVariable Long id) {
        service.deleteById(id);
    }
}
