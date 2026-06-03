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

import br.com.fiap.api_aquaroute.dto.trechofluvial.TrechoFluvialCreateRequest;
import br.com.fiap.api_aquaroute.dto.trechofluvial.TrechoFluvialMapper;
import br.com.fiap.api_aquaroute.dto.trechofluvial.TrechoFluvialResponse;
import br.com.fiap.api_aquaroute.dto.trechofluvial.TrechoFluvialUpdateRequest;
import br.com.fiap.api_aquaroute.model.TrechoFluvial;
import br.com.fiap.api_aquaroute.services.TrechoFluvialService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v2/trechos-fluviais")
@Tag(name = "Trechos Fluviais", description = "Gerenciamento dos trechos navegáveis")
public class TrechoController {
      @Autowired
    private TrechoFluvialService service;

    @Autowired
    private TrechoFluvialMapper mapper;

    @PostMapping
    @Operation(summary = "Cadastrar trecho fluvial")
    public TrechoFluvialResponse create(
            @RequestBody TrechoFluvialCreateRequest request) {

        TrechoFluvial trecho = mapper.toModel(request);

        trecho = service.createOrUpdate(trecho);

        return mapper.toDto(trecho);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar trecho por ID")
    public TrechoFluvialResponse findById(@PathVariable Long id) {

        TrechoFluvial trecho = service.findById(id).orElseThrow();

        return mapper.toDto(trecho);
    }

    @GetMapping
    @Operation(summary = "Listar trechos fluviais")
    public List<TrechoFluvialResponse> findAll() {

        return service.findAll()
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar trecho fluvial")
    public TrechoFluvialResponse update(
            @PathVariable Long id,
            @RequestBody TrechoFluvialUpdateRequest request) {

        TrechoFluvial trecho = mapper.toModel(id, request);

        trecho = service.createOrUpdate(trecho);

        return mapper.toDto(trecho);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir trecho fluvial")
    public void deleteById(@PathVariable Long id) {
        service.deleteById(id);
    }
}
