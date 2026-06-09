package com.cloud.common.core.util;

import cn.hutool.core.util.StrUtil;
import com.cloud.common.core.constant.Constants;
import com.cloud.common.core.context.SecurityContextHolder;
import com.cloud.common.core.domain.LoginUser;

public class SecurityUtils {

    public static Long getUserId() {
        return SecurityContextHolder.getUserId();
    }

    public static String getUsername() {
        return SecurityContextHolder.getUsername();
    }

    public static LoginUser getLoginUser() {
        return SecurityContextHolder.getLoginUser();
    }

    public static boolean isSuperAdmin() {
        return Constants.SUPER_ADMIN_ID == getUserId();
    }

    public static void setLoginUser(LoginUser loginUser) {
        SecurityContextHolder.setLoginUser(loginUser);
    }

    public static void clear() {
        SecurityContextHolder.clear();
    }

    public static String getToken(String token) {
        if (StrUtil.isNotBlank(token) && token.startsWith(Constants.TOKEN_PREFIX)) {
            return token.substring(Constants.TOKEN_PREFIX.length());
        }
        return token;
    }
}
