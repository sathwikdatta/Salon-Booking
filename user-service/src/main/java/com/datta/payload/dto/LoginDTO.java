package com.datta.payload.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.Data;

@Data
public class LoginDTO {

    @JsonAlias("email")
    private String username;
    private String email;
    private String password;
}
