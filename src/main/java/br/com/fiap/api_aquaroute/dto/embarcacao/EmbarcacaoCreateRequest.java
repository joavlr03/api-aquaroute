package br.com.fiap.api_aquaroute.dto.embarcacao;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class EmbarcacaoCreateRequest {
    @NotBlank(message = "O nome da embarcação deve ser fornecido")
    @Size(min = 3, message = "O nome deve ter no minimo 3 caracteres" )
    private String nomeEmbarcacao;

    @NotBlank(message = "O tipo de embarcacao deve ser informado")
    private String tipoEmbarcacao;

    @NotBlank(message = "Informe a capacidade de carga")
    private Double capacidadeCarga;

    
    private int anoFabricacao;


    public String getNomeEmbarcacao() {
        return nomeEmbarcacao;
    }


    public void setNomeEmbarcacao(String nomeEmbarcacao) {
        this.nomeEmbarcacao = nomeEmbarcacao;
    }


    public String getTipoEmbarcacao() {
        return tipoEmbarcacao;
    }


    public void setTipoEmbarcacao(String tipoEmbarcacao) {
        this.tipoEmbarcacao = tipoEmbarcacao;
    }


    public Double getCapacidadeCarga() {
        return capacidadeCarga;
    }


    public void setCapacidadeCarga(Double capacidadeCarga) {
        this.capacidadeCarga = capacidadeCarga;
    }


    public int getAnoFabricacao() {
        return anoFabricacao;
    }


    public void setAnoFabricacao(int anoFabricacao) {
        this.anoFabricacao = anoFabricacao;
    }
}


