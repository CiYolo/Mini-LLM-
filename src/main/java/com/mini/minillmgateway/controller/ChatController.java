package com.mini.minillmgateway.controller;

import com.mini.minillmgateway.dto.ChatRequest;
import com.mini.minillmgateway.dto.ChatResponse;
import com.mini.minillmgateway.dto.Result;
import com.mini.minillmgateway.service.ChatService;
import com.mini.minillmgateway.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/v1")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @PostMapping("/chat")
    public Result<ChatResponse> chat(@RequestBody ChatRequest request, HttpServletRequest httpRequest) {
        String token = httpRequest.getHeader("Authorization").substring(7);
        String username = JwtUtil.parseToken(token);
        ChatResponse response = chatService.chat(username, request);
        return Result.success(response);
    }
}