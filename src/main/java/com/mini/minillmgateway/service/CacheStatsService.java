package com.mini.minillmgateway.service;

import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicLong;

@Service
public class CacheStatsService {

    private final AtomicLong totalRequests = new AtomicLong(0);
    private final AtomicLong hitCount = new AtomicLong(0);

    public void recordRequest(boolean hit) {
        totalRequests.incrementAndGet();
        if (hit) {
            hitCount.incrementAndGet();
        }
    }

    public double getHitRate() {
        long total = totalRequests.get();
        if (total == 0) {
            return 0.0;
        }
        return (double) hitCount.get() / total * 100;
    }

    public long getTotalRequests() {
        return totalRequests.get();
    }

    public long getHitCount() {
        return hitCount.get();
    }

    public void reset() {
        totalRequests.set(0);
        hitCount.set(0);
    }
}