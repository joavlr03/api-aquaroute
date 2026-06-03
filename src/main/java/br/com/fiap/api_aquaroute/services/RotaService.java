package br.com.fiap.api_aquaroute.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.fiap.api_aquaroute.model.Rota;
import br.com.fiap.api_aquaroute.repository.RotaRepository;


@Service
public class RotaService {

    @Autowired
    private RotaRepository repository;

    public Rota createOrUpdate(Rota rota) {
        return repository.save(rota);
    }

    public Optional<Rota> findById(Long id) {
        return repository.findById(id);
    }

    public List<Rota> findAll() {
        return repository.findAll();
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}

