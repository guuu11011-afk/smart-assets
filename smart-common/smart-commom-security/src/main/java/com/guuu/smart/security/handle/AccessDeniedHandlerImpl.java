package com.guuu.smart.security.handle;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.guuu.smart.core.domain.result.CommonResult;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.Serializable;

/**
 * 授权失败处理类 返回403
 */
@Component
public class AccessDeniedHandlerImpl implements AccessDeniedHandler, Serializable {
    private static final long serialVersionUID = 1L;

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response,
                       AccessDeniedException accessDeniedException) throws IOException {
        int code = HttpStatus.FORBIDDEN.value();
        String msg = StrUtil.format("请求访问：{}，权限不足", request.getRequestURI());
        response.setStatus(200);
        response.setContentType("application/json");
        response.setCharacterEncoding("utf-8");
        response.getWriter().print(JSONUtil.parseObj(CommonResult.error(code, msg)));
    }
}
