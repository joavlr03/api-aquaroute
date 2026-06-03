package br.com.fiap.api_aquaroute.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.fiap.api_aquaroute.model.TrechoFluvial;
import br.com.fiap.api_aquaroute.repository.TrechoFluvialRepository;


@Service
public class TrechoFluvialService {

    @Autowired
    private TrechoFluvialRepository repository;

    public TrechoFluvial createOrUpdate(TrechoFluvial trechoFluvial) {
        return repository.save(trechoFluvial);
    }

    public Optional<TrechoFluvial> findById(Long id) {
        return repository.findById(id);
    }

    public List<TrechoFluvial> findAll() {
        return repository.findAll();
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}

