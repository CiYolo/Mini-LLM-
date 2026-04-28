package com.mini.minillmgateway.annotation;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface RateLimit {
    // 限流的维度 key，支持 SpEL 表达式，例如 "#userId"
    String key() default "";
    // QPS，默认从配置读取
    double qps() default 0;
    // 桶容量，默认从配置读取
    int capacity() default 0;
}