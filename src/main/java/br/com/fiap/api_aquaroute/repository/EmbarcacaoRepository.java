package br.com.fiap.api_aquaroute.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.fiap.api_aquaroute.model.Embarcacao;

public interface EmbarcacaoRepository extends JpaRepository<Embarcacao, Long> {

}