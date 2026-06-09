package com.cloud.auth.service;

import com.cloud.api.auth.domain.LoginBody;
import com.cloud.api.auth.domain.TokenVO;

public interface AuthService {

    TokenVO login(LoginBody loginBody);

    void logout(String token);

    TokenVO refreshToken(String token);
}
