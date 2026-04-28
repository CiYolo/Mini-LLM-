package com.mini.minillmgateway.service;

import org.springframework.stereotype.Service;

@Service
public class RateLimitService {
    public boolean allowRequest(String key, int limit, long second) {
        return true;
    }
}