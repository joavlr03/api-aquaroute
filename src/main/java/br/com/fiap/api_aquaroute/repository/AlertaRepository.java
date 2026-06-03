package br.com.fiap.api_aquaroute.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.fiap.api_aquaroute.model.Alerta;

public interface AlertaRepository extends JpaRepository<Alerta, Long> {

}
