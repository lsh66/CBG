package com.cbg;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@EnableAspectJAutoProxy(exposeProxy = true)
@MapperScan("com.cbg.mapper")
@SpringBootApplication
public class CBGApplication {

    public static void main(String[] args) {
        SpringApplication.run(CBGApplication.class, args);
    }

}
