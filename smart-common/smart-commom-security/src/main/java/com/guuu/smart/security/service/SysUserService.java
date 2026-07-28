package com.guuu.smart.security.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.guuu.smart.core.domain.result.CommonResult;
import com.guuu.smart.security.domain.dto.LoginByPasswordDto;
import com.guuu.smart.security.domain.entity.SysUserEntity;
import com.guuu.smart.security.domain.security.SmartLoginUser;
import com.guuu.smart.security.mapper.SysUserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class SysUserService extends ServiceImpl<SysUserMapper,SysUserEntity> {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;

    public CommonResult loginByPassword(LoginByPasswordDto dto) {

        String userName = dto.getUserName();
        String password = dto.getPassword();
        // 用户验证
        Authentication authentication = null;
        try
        {

            UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(userName, password);
            authentication = authenticationManager.authenticate(authenticationToken);
        }
        catch (Exception e)
        {
                throw new RuntimeException("用户名或密码错误");
        }

        SmartLoginUser smartLoginUser = (SmartLoginUser)authentication.getPrincipal();
        String token = tokenService.createToken(smartLoginUser);
        Map<String,Object> result = new HashMap<>();
        result.put("token",token);
        return CommonResult.success(result);
    }
}
