package com.example.Confeitaria.dto.response;

import com.example.Confeitaria.enums.Status;

public class BoloAtualizadoDTOResponse {

    private Integer id;
    private String nome;
    private String descricao;
    private Status status;

    public BoloAtualizadoDTOResponse() {
    }

    public BoloAtualizadoDTOResponse(Integer id, String nome, String descricao, Status status) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.status = status;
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
}
