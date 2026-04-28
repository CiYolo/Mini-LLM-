package com.mini.minillmgateway.controller;

import com.mini.minillmgateway.service.CacheStatsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/stats")
public class StatsController {

    @Autowired
    private CacheStatsService cacheStatsService;

    @GetMapping("/cache-hit-rate")
    public Map<String, Object> getCacheHitRate() {
        Map<String, Object> result = new HashMap<>();
        result.put("hitRate", cacheStatsService.getHitRate());
        result.put("totalRequests", cacheStatsService.getTotalRequests());
        result.put("hitCount", cacheStatsService.getHitCount());
        return result;
    }
}