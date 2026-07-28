package com.guuu.smart.server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan("com.guuu.smart")
public class SmartAssetsApplication {

    public static void main(String[] args)
    {
        SpringApplication.run(SmartAssetsApplication.class, args);
        System.out.println("(♥◠‿◠)ﾉﾞ  Smart Assets 启动成功   ლ(´ڡ`ლ)ﾞ ");
    }
}
