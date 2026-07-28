package com.guuu.smart.security.domain.security;

import com.guuu.smart.security.domain.entity.SysUserEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;

public class SmartLoginUser implements UserDetails {




    private Long userId;


    private String username;


    private String nickname;


    @Schema(description = "用户头像")
    private String avatar;

    private SysUserEntity sysUser;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return null;
    }

    @Override
    public String getPassword() {
        return sysUser.getPassword();
    }

    @Override
    public String getUsername() {
        return sysUser.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    public Long getUserId() {
        return sysUser.getUserId();
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getNickname() {
        return sysUser.getNickname();
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getAvatar() {
        return sysUser.getAvatar();
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public SysUserEntity getSysUser() {
        return sysUser;
    }

    public void setSysUser(SysUserEntity sysUser) {
        this.sysUser = sysUser;
    }

    public SmartLoginUser(SysUserEntity sysUserEntity){
        this.sysUser = sysUserEntity;
    }
}
