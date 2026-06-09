package com.cloud.api.auth.domain;

import lombok.Data;

import java.io.Serializable;
import java.util.Set;

@Data
public class TokenVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String accessToken;
    private String refreshToken;
    private Long expiresIn;
    private String tokenType;
    private Long userId;
    private String username;
    private Set<String> roles;
    private Set<String> permissions;
}
