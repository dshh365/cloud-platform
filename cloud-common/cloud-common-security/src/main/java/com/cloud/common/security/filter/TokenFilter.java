package com.cloud.common.security.filter;

import com.cloud.common.core.constant.Constants;
import com.cloud.common.core.context.SecurityContextHolder;
import com.cloud.common.core.domain.LoginUser;
import com.cloud.common.security.service.TokenService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.annotation.Resource;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Slf4j
@Component
public class TokenFilter extends OncePerRequestFilter {

    @Resource
    private TokenService tokenService;

    @Value("${token.excludedPaths:}")
    private String[] excludedPaths;

    private final AntPathMatcher pathMatcher = new AntPathMatcher();

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        try {
            String token = request.getHeader(Constants.TOKEN_HEADER);
            if (StringUtils.hasText(token)) {
                LoginUser loginUser = tokenService.getLoginUser(token);
                if (loginUser != null) {
                    SecurityContextHolder.setLoginUser(loginUser);
                }
            }
        } catch (Exception e) {
            log.error("Token过滤器异常", e);
        }
        try {
            filterChain.doFilter(request, response);
        } finally {
            SecurityContextHolder.clear();
        }
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getServletPath();
        if (excludedPaths != null) {
            for (String pattern : excludedPaths) {
                if (StringUtils.hasText(pattern) && pathMatcher.match(pattern.trim(), path)) {
                    return true;
                }
            }
        }
        return false;
    }
}
