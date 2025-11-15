package com.example.Confeitaria.dto.request;

import java.util.List;

public class BoloDTORequest {

    private String nome;
    private String descricao;
    private List<IngredienteDTORequest> ingredientes;

    public BoloDTORequest() {
    }

    public BoloDTORequest(String nome, String descricao, List<IngredienteDTORequest> ingredientes) {
        this.nome = nome;
        this.descricao = descricao;
        this.ingredientes = ingredientes;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public List<IngredienteDTORequest> getIngredientes() {
        return ingredientes;
    }

    public void setIngredientes(List<IngredienteDTORequest> ingredientes) {
        this.ingredientes = ingredientes;
    }
}
