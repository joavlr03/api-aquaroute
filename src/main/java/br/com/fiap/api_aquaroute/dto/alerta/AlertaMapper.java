package br.com.fiap.api_aquaroute.dto.alerta;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import br.com.fiap.api_aquaroute.model.Alerta;

@Component
public class AlertaMapper {
    
    private final ModelMapper modelMapper = new ModelMapper();

    public Alerta toModel(AlertaCreateRequest dto) {
        return modelMapper.map(dto, Alerta.class);
    }

    public AlertaResponse toDto(Alerta entity) {
        return modelMapper.map(entity, AlertaResponse.class);
    }

    public Alerta toModel(Long id, AlertaUpdateRequest dto) {
        Alerta alerta = modelMapper.map(dto, Alerta.class);
        alerta.setId(id);
        return alerta;
    }
}

