package com.mini.minillmgateway.service;

import com.mini.minillmgateway.service.model.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class RouterService {

    @Autowired
    @Qualifier("oldModelService")
    private ModelService oldModelService;

    @Autowired
    @Qualifier("newModelService")
    private ModelService newModelService;

    @Value("${gray.ratio:0.0}")
    private double grayRatio;

    private final Random random = new Random();

    /**
     * 原有路由：根据用户等级（非灰度场景）
     */
    public ModelService route(Integer userLevel) {
        if (userLevel != null && userLevel >= 2) {
            return newModelService;
        } else {
            return oldModelService;
        }
    }

    /**
     * 灰度路由：根据灰度比例随机决定，同时保留等级白名单
     * @param userLevel 用户等级
     * @param username  用户名（用于日志）
     * @return 选择的模型服务
     */
    public ModelService routeWithGray(Integer userLevel, String username) {
        // 等级 >= 2 的用户直接使用新模型（白名单）
        if (userLevel != null && userLevel >= 2) {
            System.out.println("[灰度] 用户等级白名单，使用新模型，用户：" + username);
            return newModelService;
        }

        // 随机比例决定
        if (random.nextDouble() < grayRatio) {
            System.out.println("[灰度] 命中新模型，用户：" + username);
            return newModelService;
        } else {
            System.out.println("[灰度] 未命中，使用旧模型，用户：" + username);
            return oldModelService;
        }
    }
}