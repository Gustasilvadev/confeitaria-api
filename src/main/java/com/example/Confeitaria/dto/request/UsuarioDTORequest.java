package com.example.Confeitaria.dto.request;

import java.util.List;

public class UsuarioDTORequest {

    private String login;
    private String senha;
    private List<String> roles;

    public UsuarioDTORequest() {
    }

    public UsuarioDTORequest(String login, String senha, List<String> roles) {
        this.login = login;
        this.senha = senha;
        this.roles = roles;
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

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }
}
