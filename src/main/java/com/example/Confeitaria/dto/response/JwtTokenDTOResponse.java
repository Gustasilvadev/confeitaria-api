package com.example.Confeitaria.dto.response;

public class JwtTokenDTOResponse {

    private String token;

    public JwtTokenDTOResponse() {
    }

    public JwtTokenDTOResponse(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
