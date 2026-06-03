package br.com.fiap.api_aquaroute.dto.trechofluvial;


public class TrechoFluvialResponse {
  
    private Long id;
    private String rioNome;
    private String trechoNome;
    private Double distanciaKm;
    private String nivelRisco;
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
