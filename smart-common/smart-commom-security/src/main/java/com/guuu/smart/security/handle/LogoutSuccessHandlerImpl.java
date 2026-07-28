package com.guuu.smart.security.handle;


import cn.hutool.json.JSONUtil;
import com.guuu.smart.core.domain.result.CommonResult;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;

import java.io.IOException;

/**
 * 自定义退出处理类 返回成功
 *
 * @author ruoyi
 */
@Configuration
public class LogoutSuccessHandlerImpl implements LogoutSuccessHandler
{
    /**
     * 退出处理
     *
     */
    @Override
    public void onLogoutSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication)
            throws IOException, ServletException
    {
//        SmartLoginUser loginUser = tokenService.getLoginUser(request);
//        SmartLoginUser loginUser = null;
//        if (loginUser != null)
//        {
//            // 删除用户缓存记录
//            tokenService.delLoginUser(loginUser.getToken());
//        }
        response.setStatus(200);
        response.setContentType("application/json");
        response.setCharacterEncoding("utf-8");
        response.getWriter().print(JSONUtil.parseObj(CommonResult.success( "退出成功")));
    }
}
