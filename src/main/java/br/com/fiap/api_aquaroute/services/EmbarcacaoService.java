package br.com.fiap.api_aquaroute.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.fiap.api_aquaroute.model.Embarcacao;
import br.com.fiap.api_aquaroute.repository.EmbarcacaoRepository;

@Service
public class EmbarcacaoService {

    @Autowired
    private EmbarcacaoRepository repository;

    public Embarcacao createOrUpdate(Embarcacao embarcacao) {
        return repository.save(embarcacao);
    }

    public Optional<Embarcacao> findById(Long id) {
        return repository.findById(id);
    }

    public List<Embarcacao> findAll() {
        return repository.findAll();
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
