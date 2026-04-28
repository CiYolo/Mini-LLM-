package com.mini.minillmgateway.dto;

import lombok.Data;

@Data
public class ChatResponse {
    private String reply;
    private Long costTime;   // 耗时（毫秒）
}