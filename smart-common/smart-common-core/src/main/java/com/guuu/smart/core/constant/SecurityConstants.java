package com.guuu.smart.core.constant;

import cn.hutool.jwt.Claims;

public class SecurityConstants {

    public static final String JWT_USERNAME = "sub";
    public static final String JWT_USERID = "userid";
    public static final String JWT_EXP = "exp";

    public static final String TOKEN_PREFIX = "Bearer ";
    public static final String LOGIN_TOKEN_KEY = "login_tokens::";
}
