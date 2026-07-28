package com.guuu.smart.sys.controller.pub;

import com.guuu.smart.core.domain.result.CommonResult;
import com.guuu.smart.security.domain.dto.LoginByPasswordDto;
import com.guuu.smart.security.service.SysUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/pub/login/")
@RestController
@Tag(name = "登录")
@RequiredArgsConstructor
public class LoginController {

    private final SysUserService sysUserService;

    @PostMapping("loginByPassword")
    @Operation(summary = "用户名密码登录")
    public CommonResult loginByPassword(@RequestBody LoginByPasswordDto dto) {
        return sysUserService.loginByPassword(dto);
    }

}
