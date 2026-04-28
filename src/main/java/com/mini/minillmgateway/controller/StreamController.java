package com.mini.minillmgateway.controller;

import com.mini.minillmgateway.service.StreamChatService;
import com.mini.minillmgateway.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import javax.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/v1")
public class StreamController {

    @Autowired
    private StreamChatService streamChatService;

    @GetMapping(value = "/chat/stream", produces = "text/event-stream")
    public SseEmitter streamChat(@RequestParam("prompt") String prompt,
                                 HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        if (token == null || !token.startsWith("Bearer ")) {
            throw new RuntimeException("未提供token");
        }
        token = token.substring(7);
        String username = JwtUtil.parseToken(token);

        SseEmitter emitter = new SseEmitter(60000L); // 60秒超时
        streamChatService.streamChat(username, prompt, emitter);
        return emitter;
    }
}