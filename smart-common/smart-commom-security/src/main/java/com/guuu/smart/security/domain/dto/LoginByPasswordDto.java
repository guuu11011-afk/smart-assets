package com.guuu.smart.security.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class LoginByPasswordDto {


    @Schema(description = "用户登录名")
    private String userName;

    @Schema(description = "用户登录密码")
    private String password;
}
