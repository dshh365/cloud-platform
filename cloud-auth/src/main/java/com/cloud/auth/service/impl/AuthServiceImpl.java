package com.cloud.auth.service.impl;

import com.cloud.api.auth.domain.LoginBody;
import com.cloud.api.auth.domain.TokenVO;
import com.cloud.api.system.feign.RemoteUserService;
import com.cloud.common.core.constant.Constants;
import com.cloud.common.core.domain.LoginUser;
import com.cloud.common.core.domain.R;
import com.cloud.common.core.exception.BusinessException;
import com.cloud.common.core.util.SecurityUtils;
import com.cloud.common.security.service.TokenService;
import com.cloud.auth.service.AuthService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashSet;
import java.util.Map;

@Slf4j
@Service
public class AuthServiceImpl implements AuthService {

    @Resource
    private TokenService tokenService;

    @Resource
    private RemoteUserService remoteUserService;

    @Override
    public TokenVO login(LoginBody loginBody) {
        R<?> userResult = remoteUserService.getUserInfoByUsername(loginBody.getUsername());
        if (userResult == null || !userResult.isSuccess()) {
            throw new BusinessException("用户不存在");
        }

        @SuppressWarnings("unchecked")
        Map<String, Object> userData = (Map<String, Object>) userResult.getData();
        if (userData == null) {
            throw new BusinessException("用户信息获取失败");
        }

        String password = (String) userData.get("password");
        Long userId = Long.valueOf(userData.get("userId").toString());

        if (!password.equals(SecurityUtils.getToken(loginBody.getPassword()))) {
            throw new BusinessException("密码错误");
        }

        Integer status = (Integer) userData.get("status");
        if (status != null && status == Constants.DISABLE_STATUS) {
            throw new BusinessException("账号已被停用");
        }

        LoginUser loginUser = tokenService.createToken(userId, loginBody.getUsername());
        loginUser.setNickname((String) userData.get("nickname"));
        loginUser.setRoles(new HashSet<>());
        loginUser.setPermissions(new HashSet<>());

        TokenVO tokenVO = new TokenVO();
        tokenVO.setAccessToken(loginUser.getToken());
        tokenVO.setRefreshToken(loginUser.getToken());
        tokenVO.setExpiresIn((long) Constants.TOKEN_EXPIRE_HOURS * 3600);
        tokenVO.setTokenType("Bearer");
        tokenVO.setUserId(userId);
        tokenVO.setUsername(loginBody.getUsername());
        tokenVO.setRoles(loginUser.getRoles());
        tokenVO.setPermissions(loginUser.getPermissions());

        return tokenVO;
    }

    @Override
    public void logout(String token) {
        tokenService.deleteToken(token);
    }

    @Override
    public TokenVO refreshToken(String token) {
        LoginUser loginUser = tokenService.getLoginUser(token);
        if (loginUser == null) {
            throw new BusinessException("Token已过期");
        }

        TokenVO tokenVO = new TokenVO();
        tokenVO.setAccessToken(loginUser.getToken());
        tokenVO.setRefreshToken(loginUser.getToken());
        tokenVO.setExpiresIn((long) Constants.TOKEN_EXPIRE_HOURS * 3600);
        tokenVO.setTokenType("Bearer");
        tokenVO.setUserId(loginUser.getUserId());
        tokenVO.setUsername(loginUser.getUsername());
        tokenVO.setRoles(loginUser.getRoles());
        tokenVO.setPermissions(loginUser.getPermissions());

        return tokenVO;
    }
}
