package com.guuu.smart.core.domain.result;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CommonResult<T> {

    private static final int SUCCESS_CODE = 200;
    private static final int ERROR_CODE = 500;

    private static final String SUCCESS_MSG = "操作成功";

    private Integer code;

    private String msg;

    private T data;

    public static <T> CommonResult<T> success() {
        return new CommonResult<>(SUCCESS_CODE,  SUCCESS_MSG, null);
    }
    public static <T> CommonResult<T> success(T data) {
        return new CommonResult<>(SUCCESS_CODE,  SUCCESS_MSG, data);
    }

    public static <T> CommonResult<T> error() {
        return new CommonResult<>(ERROR_CODE,  "", null);
    }

    public static <T> CommonResult<T> error(int errorCode,String msg) {
        return new CommonResult<>(errorCode,  msg, null);
    }
    public static <T> CommonResult<T> error(String msg) {
        return new CommonResult<>(ERROR_CODE,  msg, null);
    }

}
