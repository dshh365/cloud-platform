package com.cloud.common.core.constant;

public interface Constants {

    String SUCCESS = "操作成功";
    String FAIL = "操作失败";

    int SUCCESS_CODE = 200;
    int FAIL_CODE = 500;

    String UTF8 = "UTF-8";

    String TOKEN_PREFIX = "Bearer ";
    String TOKEN_HEADER = "Authorization";
    String USER_ID_HEADER = "X-User-Id";
    String USERNAME_HEADER = "X-Username";
    String TENANT_ID_HEADER = "X-Tenant-Id";

    long CACHE_1_MIN = 60;
    long CACHE_5_MIN = 300;
    long CACHE_10_MIN = 600;
    long CACHE_1_HOUR = 3600;
    long CACHE_1_DAY = 86400;

    int TOKEN_EXPIRE_HOURS = 24;
    int REFRESH_EXPIRE_HOURS = 72;

    String LOGIN_TOKEN_KEY = "login_tokens:";
    String CAPTCHA_CODE_KEY = "captcha_codes:";
    String RATE_LIMIT_KEY = "rate_limit:";

    int SUPER_ADMIN_ID = 1;
    int NORMAL_STATUS = 0;
    int DISABLE_STATUS = 1;
}
