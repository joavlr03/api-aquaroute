package br.com.fiap.api_aquaroute.dto.trechofluvial;

public class TrechoFluvialUpdateRequest {
    private String trechoNome;
    private Double distanciaKm;
    private String rioNome;
    private String nivelRisco;
    private String profundidadeRio;

    public String getProfundidadeRio() {
        return profundidadeRio;
    }

    public void setProfundidadeRio(String profundidadeRio) {
        this.profundidadeRio = profundidadeRio;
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

    public String getRioNome() {
        return rioNome;
    }

    public void setRioNome(String rioNome) {
        this.rioNome = rioNome;
    }

    public String getNivelRisco() {
        return nivelRisco;
    }

    public void setNivelRisco(String nivelRisco) {
        this.nivelRisco = nivelRisco;
    }
}
