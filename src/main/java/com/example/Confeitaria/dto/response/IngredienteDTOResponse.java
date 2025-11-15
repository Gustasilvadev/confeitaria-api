package com.example.Confeitaria.dto.response;

import com.example.Confeitaria.enums.Status;

public class IngredienteDTOResponse {

    private Integer id;
    private String nome;
    private String quantidade;
    private Status status;
    private Integer boloId;

    public IngredienteDTOResponse() {
    }

    public IngredienteDTOResponse(Integer id, String nome, String quantidade, Status status, Integer boloId) {
        this.id = id;
        this.nome = nome;
        this.quantidade = quantidade;
        this.status = status;
        this.boloId = boloId;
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

    public String getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(String quantidade) {
        this.quantidade = quantidade;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Integer getBoloId() {
        return boloId;
    }

    public void setBoloId(Integer boloId) {
        this.boloId = boloId;
    }
}
