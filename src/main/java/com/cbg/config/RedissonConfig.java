package com.cbg.config;

import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RedissonConfig {


    //@Bean用来告诉 Spring 容器，这个方法会返回一个对象，这个对象需要被 Spring 管理，并作为一个 Spring Bean 供其他类依赖注入。
    @Bean
    public RedissonClient redissonClient(){
        // 配置
        Config config = new Config();
        config.useSingleServer().setAddress("redis://192.168.228.128:6379")
                .setPassword("1234");
        // 创建RedissonClient对象
        return Redisson.create(config);
    }
}
