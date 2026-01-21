package com.cbg.utils;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class RedisData {
    // 过期时间
    private LocalDateTime expireTime;
    //存储数据的对象
    private Object data;
}
