package br.com.fiap.api_aquaroute.dto.rota;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import br.com.fiap.api_aquaroute.model.Rota;

@Component
public class RotaMapper {
    private final ModelMapper modelMapper = new ModelMapper();

    public Rota toModel(RotaCreateRequest dto) {
        Rota rota = modelMapper.map(dto, Rota.class);
        rota.setStatus("ativo");
        return rota;
    }

    public RotaResponse toDto(Rota entity) {
        return modelMapper.map(entity, RotaResponse.class);
    }

    public Rota toModel(Long id, RotaUpdateRequest dto) {
        Rota rota = modelMapper.map(dto, Rota.class);
        rota.setId(id);
        return rota;
    }
}
