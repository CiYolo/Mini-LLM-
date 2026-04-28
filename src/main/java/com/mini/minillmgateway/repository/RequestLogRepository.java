package com.mini.minillmgateway.repository;

import com.mini.minillmgateway.entity.RequestLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RequestLogRepository extends JpaRepository<RequestLog, Long> {
}