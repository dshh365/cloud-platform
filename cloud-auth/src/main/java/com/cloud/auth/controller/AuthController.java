package com.cloud.auth.controller;

import com.cloud.api.auth.domain.LoginBody;
import com.cloud.api.auth.domain.TokenVO;
import com.cloud.auth.service.AuthService;
import com.cloud.common.core.domain.R;
import com.cloud.common.log.annotation.Log;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

@Slf4j
@RestController
@RequestMapping("/auth")
@Tag(name = "认证管理", description = "登录、登出、Token刷新")
public class AuthController {

    @Resource
    private AuthService authService;

    @PostMapping("/login")
    @Operation(summary = "登录")
    @Log(title = "登录", logType = Log.LogType.LOGIN)
    public R<TokenVO> login(@RequestBody @Valid LoginBody loginBody) {
        TokenVO tokenVO = authService.login(loginBody);
        return R.ok(tokenVO);
    }

    @PostMapping("/logout")
    @Operation(summary = "登出")
    public R<Void> logout(@RequestHeader(value = "Authorization", required = false) String token) {
        if (token != null && !token.isEmpty()) {
            authService.logout(token.replace("Bearer ", ""));
        }
        return R.ok();
    }

    @PostMapping("/refresh")
    @Operation(summary = "刷新Token")
    public R<TokenVO> refresh(@RequestHeader("Authorization") String token) {
        TokenVO tokenVO = authService.refreshToken(token.replace("Bearer ", ""));
        return R.ok(tokenVO);
    }
}
