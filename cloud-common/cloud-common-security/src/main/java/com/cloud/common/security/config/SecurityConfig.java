package com.cloud.common.security.config;

import com.cloud.common.security.filter.TokenFilter;
import com.cloud.common.security.service.TokenService;
import com.cloud.common.security.service.impl.TokenServiceImpl;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SecurityConfig {

    @Bean
    @ConditionalOnMissingBean(TokenService.class)
    public TokenService tokenService() {
        return new TokenServiceImpl();
    }

    @Bean
    public TokenFilter tokenFilter() {
        return new TokenFilter();
    }
}
