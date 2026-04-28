package com.mini.minillmgateway.service.model.impl;

import com.mini.minillmgateway.service.model.ModelService;
import org.springframework.stereotype.Service;

@Service("oldModelService")
public class OldModelService implements ModelService {

    @Override
    public String chat(String prompt) {
        // 模拟耗时
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return "【旧模型回复】" + prompt + " 的模拟回复（旧版）";
    }
}