package br.com.fiap.api_aquaroute.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "tb_trechos_fluviais")
public class TrechoFluvial {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String rioNome;

    @Column(name = "trecho_nome", length = 100, 
    columnDefinition="char(100)", nullable = false)
    private String trechoNome;

    @Column(name = "distancia_km")
    private Double distanciaKm;

    @Column(name = "nivel_risco", nullable = false)
    private String nivelRisco;
    
    @Column(name = "profundidade_rio")
    private Double profundidadeRio;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRioNome() {
        return rioNome;
    }

    public void setRioNome(String rioNome) {
        this.rioNome = rioNome;
    }

    public String getTrechoNome() {
        return trechoNome;
    }

    public void setTrechoNome(String trechoNome) {
        this.trechoNome = trechoNome;
    }

    public Double getDistanciaKm() {
        return distanciaKm;
    }

    public void setDistanciaKm(Double distanciaKm) {
        this.distanciaKm = distanciaKm;
    }

    public String getNivelRisco() {
        return nivelRisco;
    }

    public void setNivelRisco(String nivelRisco) {
        this.nivelRisco = nivelRisco;
    }

    public Double getProfundidadeRio() {
        return profundidadeRio;
    }

    public void setProfundidadeRio(Double profundidadeRio) {
        this.profundidadeRio = profundidadeRio;
    }

   
    
}
