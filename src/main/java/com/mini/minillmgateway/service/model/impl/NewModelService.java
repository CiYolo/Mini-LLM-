package com.mini.minillmgateway.service.model.impl;

import com.mini.minillmgateway.service.model.ModelService;
import org.springframework.stereotype.Service;

@Service("newModelService")
public class NewModelService implements ModelService {

    @Override
    public String chat(String prompt) {
      try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return "【新模型回复】" + prompt + " 的模拟回复（新版）";
    }
}