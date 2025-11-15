package com.example.Confeitaria.dto.request;

public class IngredienteAtualizarDTORequest {

    private String nome;
    private String quantidade;
    private Integer boloId;

    public IngredienteAtualizarDTORequest() {
    }

    public IngredienteAtualizarDTORequest(String nome, String quantidade, Integer boloId) {
        this.nome = nome;
        this.quantidade = quantidade;
        this.boloId = boloId;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(String quantidade) {
        this.quantidade = quantidade;
    }

    public Integer getBoloId() {
        return boloId;
    }

    public void setBoloId(Integer boloId) {
        this.boloId = boloId;
    }
}
