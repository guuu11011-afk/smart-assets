package com.guuu.smart.security.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@TableName("sys_user")
public class SysUserEntity extends BaseEntity{

    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "用户登录名")
    private String username;

    @Schema(description = "用户昵称")
    private String nickname;

    @Schema(description = "用户密码")
    private String password;

    @Schema(description = "用户头像")
    private String avatar;





}
