package br.com.fiap.api_aquaroute.dto.rota;

import jakarta.validation.constraints.NotBlank;

public class RotaCreateRequest {

    @NotBlank(message = "Origem é obrigatório")
    private String origem;

    @NotBlank(message = "Destino é obrigatório")
    private String destino;

    private Double distanciaKm;

    private Double tempoEstimado;

    public String getOrigem() {
        return origem;
    }

    public void setOrigem(String origem) {
        this.origem = origem;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public Double getDistanciaKm() {
        return distanciaKm;
    }

    public void setDistanciaKm(Double distanciaKm) {
        this.distanciaKm = distanciaKm;
    }

    public Double getTempoEstimado() {
        return tempoEstimado;
    }

    public void setTempoEstimado(Double tempoEstimado) {
        this.tempoEstimado = tempoEstimado;
    }
    

   

}
