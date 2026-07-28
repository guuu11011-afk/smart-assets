package com.guuu.smart.security.service;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.guuu.smart.security.domain.entity.SysUserEntity;
import com.guuu.smart.security.domain.security.SmartLoginUser;
import com.guuu.smart.security.mapper.SysUserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class SmartUserDetailsService implements UserDetailsService {

    @Autowired
    private SysUserMapper sysUserMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

            SysUserEntity sysUser = sysUserMapper.selectOne(Wrappers.<SysUserEntity>lambdaQuery().eq(SysUserEntity::getUsername, username));
            return new SmartLoginUser(sysUser);
    }
}
