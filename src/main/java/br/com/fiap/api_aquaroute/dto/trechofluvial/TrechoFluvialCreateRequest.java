package br.com.fiap.api_aquaroute.dto.trechofluvial;

import jakarta.validation.constraints.NotBlank;


public class TrechoFluvialCreateRequest {
  
    @NotBlank(message = "O nome do trecho deve ser informado")
    private String trechoNome;
    

    private Double distanciaKm;
    private String rioNome;
    private Double profundidadeRio;

    @NotBlank(message = "O risco deve ser informado")
    private String nivelRisco;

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

    public String getRioNome() {
        return rioNome;
    }

    public void setRioNome(String rioNome) {
        this.rioNome = rioNome;
    }

    public double getProfundidadeRio() {
        return profundidadeRio;
    }

    public void setProfundidadeRio(double profundidadeRio) {
        this.profundidadeRio = profundidadeRio;
    }

    public String getNivelRisco() {
        return nivelRisco;
    }

    public void setNivelRisco(String nivelRisco) {
        this.nivelRisco = nivelRisco;
    }

   

    

}
