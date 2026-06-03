package br.com.fiap.api_aquaroute.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.fiap.api_aquaroute.model.Alerta;
import br.com.fiap.api_aquaroute.repository.AlertaRepository;


@Service
public class AlertaService {

    @Autowired
    private AlertaRepository repository;

    public Alerta createOrUpdate(Alerta alerta) {
        return repository.save(alerta);
    }

    public Optional<Alerta> findById(Long id) {
        return repository.findById(id);
    }

    public List<Alerta> findAll() {
        return repository.findAll();
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
