package com.example.Confeitaria.dto.request;

public class BoloAtualizarDTORequest {

    private String nome;
    private String descricao;

    public BoloAtualizarDTORequest() {
    }

    public BoloAtualizarDTORequest(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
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
}
