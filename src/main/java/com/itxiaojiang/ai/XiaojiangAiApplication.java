package com.itxiaojiang.ai;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.itxiaojiang.ai.mapper")
public class XiaojiangAiApplication {

    public static void main(String[] args) {
        SpringApplication.run(XiaojiangAiApplication.class, args);
    }

}
