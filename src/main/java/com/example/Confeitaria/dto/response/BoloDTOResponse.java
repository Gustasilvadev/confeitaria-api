package com.example.Confeitaria.dto.response;

import com.example.Confeitaria.enums.Status;

import java.util.List;

public class BoloDTOResponse {

    private Integer id;
    private String nome;
    private String descricao;
    private Status status;

    private List<IngredienteDTOResponse> ingredientes;

    public BoloDTOResponse() {
    }

    public BoloDTOResponse(Integer id, String nome, String descricao, Status status, List<IngredienteDTOResponse> ingredientes) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.status = status;
        this.ingredientes = ingredientes;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public List<IngredienteDTOResponse> getIngredientes() {
        return ingredientes;
    }

    public void setIngredientes(List<IngredienteDTOResponse> ingredientes) {
        this.ingredientes = ingredientes;
    }
}
