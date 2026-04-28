package com.mini.minillmgateway.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "rate.limit")
public class RateLimitConfig {

    // 默认用户 QPS，可配置
    private double userQps = 5.0;

    // 桶容量，建议为 QPS 的 1.5~2 倍，允许短暂突发
    private int userCapacity = 10;

    public double getUserQps() {
        return userQps;
    }

    public void setUserQps(double userQps) {
        this.userQps = userQps;
    }

    public int getUserCapacity() {
        return userCapacity;
    }

    public void setUserCapacity(int userCapacity) {
        this.userCapacity = userCapacity;
    }
}