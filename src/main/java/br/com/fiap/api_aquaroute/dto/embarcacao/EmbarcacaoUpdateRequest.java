package br.com.fiap.api_aquaroute.dto.embarcacao;

public class EmbarcacaoUpdateRequest {
    private String nomeEmbarcacao;
    private String tipoEmbarcacao;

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

}
