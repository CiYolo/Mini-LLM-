package com.mini.minillmgateway.service;

import com.mini.minillmgateway.entity.RequestLog;
import com.mini.minillmgateway.entity.User;
import com.mini.minillmgateway.repository.RequestLogRepository;
import com.mini.minillmgateway.repository.UserRepository;
import com.mini.minillmgateway.service.model.ModelService;
import com.mini.minillmgateway.util.TextChunker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
public class StreamChatService {

    @Autowired
    private RouterService routerService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RequestLogRepository requestLogRepository;

    private final ExecutorService executor = Executors.newCachedThreadPool();

    public void streamChat(String username, String prompt, SseEmitter emitter) {
        CompletableFuture.runAsync(() -> {
            long startTime = System.currentTimeMillis();
            try {
                User user = userRepository.findByUsername(username)
                        .orElseThrow(() -> new RuntimeException("用户不存在"));

                // 灰度路由选择模型
                ModelService model = routerService.routeWithGray(user.getLevel(), username);
                String fullReply = model.chat(prompt);

                // 按词语分块
                List<String> chunks = TextChunker.splitIntoWords(fullReply);
                for (String chunk : chunks) {
                    // 可选：每个块之间延迟 30ms，模拟生成节奏
                    Thread.sleep(30);
                    emitter.send(SseEmitter.event().data(chunk));
                }
                emitter.complete();

                // 记录日志
                long cost = System.currentTimeMillis() - startTime;
                RequestLog log = new RequestLog();
                log.setUsername(username);
                log.setRequestUrl("/api/v1/chat/stream");
                log.setRequestMethod("GET");
                log.setRequestBody(prompt);
                log.setResponseBody(fullReply);
                log.setCostTime(cost);
                requestLogRepository.save(log);

            } catch (Exception e) {
                try {
                    emitter.send(SseEmitter.event().name("error").data(e.getMessage()));
                    emitter.complete();
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        }, executor);
    }
}