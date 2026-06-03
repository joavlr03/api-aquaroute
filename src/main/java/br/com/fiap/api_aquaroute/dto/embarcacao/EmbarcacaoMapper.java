package br.com.fiap.api_aquaroute.dto.embarcacao;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;
import br.com.fiap.api_aquaroute.model.Embarcacao;


@Component
public class EmbarcacaoMapper {
    private final ModelMapper modelMapper = new ModelMapper();



    public Embarcacao toModel(EmbarcacaoCreateRequest dto) {
        return modelMapper.map(dto, Embarcacao.class);
    }

    public EmbarcacaoResponse toDto(Embarcacao entity) {
        return modelMapper.map(entity, EmbarcacaoResponse.class);
    }

    public Embarcacao toModel(Long id, EmbarcacaoUpdateRequest dto) {
        Embarcacao embarcacao = modelMapper.map(dto, Embarcacao.class);
        embarcacao.setId(id);
        return embarcacao;
    }
}
