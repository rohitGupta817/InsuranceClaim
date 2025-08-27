package com.axieva.InsuranceClaim.Dtos;


import lombok.Data;

@Data
public class LoginResponse {

    String token;

    long expirationDate;

    public LoginResponse(String jwtToken, long jwtExpiration) {

        this.token = jwtToken;
        this.expirationDate = jwtExpiration;

    }
}
