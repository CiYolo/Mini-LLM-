package com.mini.minillmgateway.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class RateLimitAspect {

    @Around("@annotation(com.mini.minillmgateway.annotation.RateLimit)")
    public Object around(ProceedingJoinPoint point) throws Throwable {
        return point.proceed();
    }
}