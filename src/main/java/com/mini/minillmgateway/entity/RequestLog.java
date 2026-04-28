package com.mini.minillmgateway.entity;

import lombok.Data;
import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "request_log")
public class RequestLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;          // 当前登录用户

    private String requestUrl;        // 请求URL

    private String requestMethod;     // 请求方法

    private String requestBody;       // 请求体（JSON字符串）

    private String responseBody;      // 响应体（JSON字符串）

    private Long costTime;            // 耗时（毫秒）

    private LocalDateTime createTime = LocalDateTime.now();
}