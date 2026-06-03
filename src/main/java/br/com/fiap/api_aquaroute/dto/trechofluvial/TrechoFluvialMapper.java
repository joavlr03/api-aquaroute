package br.com.fiap.api_aquaroute.dto.trechofluvial;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import br.com.fiap.api_aquaroute.model.TrechoFluvial;

@Component
public class TrechoFluvialMapper {
      private final ModelMapper modelMapper = new ModelMapper();

    public TrechoFluvial toModel(TrechoFluvialCreateRequest dto) {
        return modelMapper.map(dto, TrechoFluvial.class);
    }

    public TrechoFluvialResponse toDto(TrechoFluvial entity) {
        return modelMapper.map(entity, TrechoFluvialResponse.class);
    }

    public TrechoFluvial toModel(Long id, TrechoFluvialUpdateRequest dto) {
        TrechoFluvial trecho = modelMapper.map(dto, TrechoFluvial.class);
        trecho.setId(id);
        return trecho;
    }
}
