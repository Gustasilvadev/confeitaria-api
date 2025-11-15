package com.example.Confeitaria.dto.response;

import com.example.Confeitaria.enums.Status;

public class IngredienteAtualizadoDTOResponse {

    private Integer id;
    private String nome;
    private String quantidade;
    private Status status;
    private BoloDTOResponse bolo;

    public IngredienteAtualizadoDTOResponse() {
    }

    public IngredienteAtualizadoDTOResponse(Integer id, String nome, String quantidade, Status status, BoloDTOResponse bolo) {
        this.id = id;
        this.nome = nome;
        this.quantidade = quantidade;
        this.status = status;
        this.bolo = bolo;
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

    public BoloDTOResponse getBolo() {
        return bolo;
    }

    public void setBolo(BoloDTOResponse bolo) {
        this.bolo = bolo;
    }
}
