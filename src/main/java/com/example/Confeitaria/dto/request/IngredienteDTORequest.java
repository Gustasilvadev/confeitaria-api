package com.example.Confeitaria.dto.request;

public class IngredienteDTORequest {

    private String nome;
    private String quantidade;

    public IngredienteDTORequest() {
    }

    public IngredienteDTORequest(String nome, String quantidade) {
        this.nome = nome;
        this.quantidade = quantidade;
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

}
