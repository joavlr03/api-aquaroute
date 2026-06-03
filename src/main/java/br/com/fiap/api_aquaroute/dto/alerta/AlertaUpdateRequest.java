package br.com.fiap.api_aquaroute.dto.alerta;

import java.time.LocalDate;

public class AlertaUpdateRequest {
    private String localizacao;
    private String descricaoAlerta;
    private LocalDate dataCriacao;

    public String getLocalizacao() {
        return localizacao;
    }


    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }


    public String getDescricaoAlerta() {
        return descricaoAlerta;
    }


    public void setDescricaoAlerta(String descricaoAlerta) {
        this.descricaoAlerta = descricaoAlerta;
    }


    public LocalDate getDataCriacao() {
        return dataCriacao;
    }


    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
}
