package com.cloud.common.security.service.impl;

import cn.hutool.core.util.IdUtil;
import com.cloud.common.core.constant.Constants;
import com.cloud.common.core.domain.LoginUser;
import com.cloud.common.core.util.SecurityUtils;
import com.cloud.common.redis.service.RedisService;
import com.cloud.common.security.service.TokenService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
public class TokenServiceImpl implements TokenService {

    @Value("${token.secret:cloud-platform-secret-key-must-be-at-least-256-bits-long!!}")
    private String secret;

    @Value("${token.expire:24}")
    private int expire;

    @Resource
    private RedisService redisService;

    @Override
    public LoginUser createToken(Long userId, String username) {
        String token = IdUtil.fastSimpleUUID();
        LoginUser loginUser = new LoginUser();
        loginUser.setUserId(userId);
        loginUser.setUsername(username);
        loginUser.setToken(token);
        loginUser.setLoginTime(System.currentTimeMillis());
        loginUser.setExpireTime(loginUser.getLoginTime() + expire * 3600 * 1000L);
        refreshToken(loginUser);
        return loginUser;
    }

    @Override
    public LoginUser getLoginUser(String token) {
        if (token == null || token.isEmpty()) {
            return null;
        }
        token = SecurityUtils.getToken(token);
        LoginUser loginUser = redisService.get(Constants.LOGIN_TOKEN_KEY + token);
        if (loginUser != null && loginUser.getExpireTime() > System.currentTimeMillis()) {
            refreshToken(loginUser);
            return loginUser;
        }
        return null;
    }

    @Override
    public void deleteToken(String token) {
        redisService.delete(Constants.LOGIN_TOKEN_KEY + token);
    }

    @Override
    public void refreshToken(LoginUser loginUser) {
        loginUser.setExpireTime(System.currentTimeMillis() + expire * 3600 * 1000L);
        redisService.set(Constants.LOGIN_TOKEN_KEY + loginUser.getToken(), loginUser, expire * 3600, java.util.concurrent.TimeUnit.SECONDS);
    }

    @Override
    public boolean validateToken(String token) {
        return getLoginUser(token) != null;
    }

    public String createJwtToken(Long userId, String username) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("user_id", userId);
        claims.put("username", username);
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(username)
                .setIssuedAt(new java.util.Date())
                .setExpiration(new java.util.Date(System.currentTimeMillis() + expire * 3600 * 1000L))
                .signWith(getSecretKey(), SignatureAlgorithm.HS512)
                .compact();
    }

    public Claims parseJwtToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSecretKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    private SecretKey getSecretKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }
}
