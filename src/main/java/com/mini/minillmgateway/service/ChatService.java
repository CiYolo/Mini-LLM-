package com.mini.minillmgateway.service;

import com.mini.minillmgateway.dto.ChatRequest;
import com.mini.minillmgateway.dto.ChatResponse;
import com.mini.minillmgateway.entity.User;
import com.mini.minillmgateway.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    @Autowired
    private RouterService routerService;

    @Autowired
    private UserRepository userRepository;

    public ChatResponse chat(String username, ChatRequest request) {
        long startTime = System.currentTimeMillis();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("用户不存在"));

        String prompt = request.getPrompt();
        var model = routerService.route(user.getLevel());
        String reply = model.chat(prompt);  // 模型内部有 sleep(100)

        long cost = System.currentTimeMillis() - startTime;
        ChatResponse response = new ChatResponse();
        response.setReply(reply);
        response.setCostTime(cost);
        return response;
    }
}