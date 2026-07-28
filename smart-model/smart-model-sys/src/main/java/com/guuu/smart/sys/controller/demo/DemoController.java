package com.guuu.smart.sys.controller.demo;

import com.guuu.smart.core.domain.result.CommonResult;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/demo/")
@RestController
@Tag(name = "测试")
@RequiredArgsConstructor
public class DemoController {


    @GetMapping("demo1")
    public CommonResult demo1(){

        return CommonResult.success();

    }
}
