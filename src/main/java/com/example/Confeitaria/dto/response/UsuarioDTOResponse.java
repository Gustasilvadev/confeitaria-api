package com.example.Confeitaria.dto.response;

import com.example.Confeitaria.entity.Role;
import com.example.Confeitaria.enums.Status;

import java.util.List;

public class UsuarioDTOResponse {

    private Integer id;
    private String login;
    private Status status;
    private List<Role> roles;

    public UsuarioDTOResponse() {
    }

    public UsuarioDTOResponse(Integer id, String login, Status status, List<Role> roles) {
        this.id = id;
        this.login = login;
        this.status = status;
        this.roles = roles;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public List<Role> getRoles() {
        return roles;
    }

    public void setRoles(List<Role> roles) {
        this.roles = roles;
    }
}
