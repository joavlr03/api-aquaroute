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

import br.com.fiap.api_aquaroute.dto.embarcacao.EmbarcacaoCreateRequest;
import br.com.fiap.api_aquaroute.dto.embarcacao.EmbarcacaoMapper;
import br.com.fiap.api_aquaroute.dto.embarcacao.EmbarcacaoResponse;
import br.com.fiap.api_aquaroute.dto.embarcacao.EmbarcacaoUpdateRequest;
import br.com.fiap.api_aquaroute.model.Embarcacao;
import br.com.fiap.api_aquaroute.services.EmbarcacaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;


@RestController 
@RequestMapping("/api/v2/embarcacoes")
@Tag(name = "Embarcações", description = "Gerenciamento de embarcações")
public class EmbarcacaoController {
      @Autowired
    private EmbarcacaoService service;

    @Autowired
    private EmbarcacaoMapper mapper;

    @PostMapping
    @Operation(summary = "Cadastrar embarcação")
    public EmbarcacaoResponse create(@RequestBody EmbarcacaoCreateRequest request) {

        Embarcacao embarcacao = mapper.toModel(request);

        embarcacao = service.createOrUpdate(embarcacao);

        return mapper.toDto(embarcacao);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar embarcação por ID")
    public EmbarcacaoResponse findById(@PathVariable Long id) {

        Embarcacao embarcacao = service.findById(id).orElseThrow();

        return mapper.toDto(embarcacao);
    }

    @GetMapping
    @Operation(summary = "Listar embarcações")
    public List <EmbarcacaoResponse> findAll() {

        return service.findAll()
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar embarcação")
    public EmbarcacaoResponse update(
            @PathVariable Long id,
            @RequestBody EmbarcacaoUpdateRequest request) {

        Embarcacao embarcacao = mapper.toModel(id, request);

        embarcacao = service.createOrUpdate(embarcacao);

        return mapper.toDto(embarcacao);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir embarcação")
    public void deleteById(@PathVariable Long id) {
        service.deleteById(id);
    }
}
