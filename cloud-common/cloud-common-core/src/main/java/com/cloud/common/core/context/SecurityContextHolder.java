package com.cloud.common.core.context;

import com.alibaba.ttl.TransmittableThreadLocal;
import com.cloud.common.core.domain.LoginUser;

public class SecurityContextHolder {

    private static final TransmittableThreadLocal<LoginUser> LOGIN_USER = new TransmittableThreadLocal<>();

    public static void setLoginUser(LoginUser loginUser) {
        LOGIN_USER.set(loginUser);
    }

    public static LoginUser getLoginUser() {
        return LOGIN_USER.get();
    }

    public static Long getUserId() {
        LoginUser user = getLoginUser();
        return user != null ? user.getUserId() : null;
    }

    public static String getUsername() {
        LoginUser user = getLoginUser();
        return user != null ? user.getUsername() : null;
    }

    public static void clear() {
        LOGIN_USER.remove();
    }
}
