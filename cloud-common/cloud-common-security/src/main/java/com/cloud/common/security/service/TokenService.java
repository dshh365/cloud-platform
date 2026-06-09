package com.cloud.common.security.service;

import com.cloud.common.core.domain.LoginUser;

public interface TokenService {

    LoginUser createToken(Long userId, String username);

    LoginUser getLoginUser(String token);

    void deleteToken(String token);

    void refreshToken(LoginUser loginUser);

    boolean validateToken(String token);
}
