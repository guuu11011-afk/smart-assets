package com.guuu.smart.security.service;


import cn.hutool.core.util.StrUtil;
import cn.hutool.jwt.JWT;
import cn.hutool.jwt.JWTUtil;
import com.guuu.smart.redis.utils.RedisUtils;
import com.guuu.smart.core.constant.SecurityConstants;
import com.guuu.smart.security.domain.entity.SysUserEntity;
import com.guuu.smart.security.domain.security.SmartLoginUser;
import com.guuu.smart.security.mapper.SysUserMapper;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * token验证处理
 *
 */
@Component
public class TokenService
{
    private static final Logger log = LoggerFactory.getLogger(TokenService.class);

    // 令牌自定义标识
    @Value("${token.header}")
    private String header;

    // 令牌秘钥
    @Value("${token.secret}")
    private String secret;

    // 令牌有效期（默认30分钟）
    @Value("${token.expireTime}")
    private int expireTime;

    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private RedisUtils redisUtils;



    protected static final long MILLIS_MINUTE = 60 * 1000;



    public String createToken(SmartLoginUser smartLoginUser) {
        long loginTime = System.currentTimeMillis();
        long tokenExpireTime = loginTime + expireTime * MILLIS_MINUTE;
        Map<String, Object> claims = new HashMap<>();
        claims.put(SecurityConstants.JWT_USERNAME, smartLoginUser.getUsername());
        claims.put(SecurityConstants.JWT_USERID, smartLoginUser.getUserId());
        claims.put(SecurityConstants.JWT_EXP, tokenExpireTime);
        String tokenKey = getTokenKey(smartLoginUser.getUserId().toString());
        redisUtils.set(tokenKey,smartLoginUser,expireTime, TimeUnit.MINUTES);
        return JWTUtil.createToken(claims, secret.getBytes());
    }

    public SmartLoginUser getLoginUser(HttpServletRequest request) {
        String token = getToken(request);
        if (StrUtil.isNotEmpty(token) &&  JWTUtil.verify(token,secret.getBytes())){

            JWT jwt = JWTUtil.parseToken(token);
            String userId = jwt.getPayload(SecurityConstants.JWT_USERID).toString();
            String tokenKey = getTokenKey(userId);
            if(redisUtils.hasKey(tokenKey)){
               return (SmartLoginUser)redisUtils.get(tokenKey);
            }else {
                SysUserEntity sysUser = sysUserMapper.selectById(userId);
                if(sysUser != null){
                    SmartLoginUser smartLoginUser = new SmartLoginUser(sysUser);
                    redisUtils.set(tokenKey,smartLoginUser,expireTime, TimeUnit.MINUTES);
                    return smartLoginUser;
                }
            }

        }
        return null;
    }

    /**
     * 获取请求token
     *
     * @param request
     * @return token
     */
    private String getToken(HttpServletRequest request)
    {
        String token = request.getHeader(header);
        if (StrUtil.isNotEmpty(token) && token.startsWith(SecurityConstants.TOKEN_PREFIX))
        {
            token = token.replace(SecurityConstants.TOKEN_PREFIX, "");
        }
        return token;
    }

    private String getTokenKey(String userId)
    {
        return SecurityConstants.LOGIN_TOKEN_KEY +userId;
    }
}
