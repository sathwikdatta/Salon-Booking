package com.datta.payload.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class TokenResponse {


    @JsonProperty("access_token")
    private String accessToken;

    @JsonProperty("refresh_token")
    private String refreshToken;

    @JsonProperty("expires_in")
    private int expires_in;

    @JsonProperty("token_type")
    private String tokenType;

    @JsonProperty("scope")
    private String scope;



}
