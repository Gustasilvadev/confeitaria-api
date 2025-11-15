package com.example.Confeitaria.dto.request;

public class UsuarioLoginDTORequest {

    private String login;
    private String senha;

    public UsuarioLoginDTORequest() {
    }

    public UsuarioLoginDTORequest(String login, String senha) {
        this.login = login;
        this.senha = senha;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}
