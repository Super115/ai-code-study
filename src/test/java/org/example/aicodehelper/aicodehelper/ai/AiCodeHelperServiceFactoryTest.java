package org.example.aicodehelper.aicodehelper.ai;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class AiCodeHelperServiceFactoryTest {
    @Resource
    private AiCodeHelperService aiCodeHelperService;

    @Test
    void aiCodeHelperService() {
        String result = aiCodeHelperService.chat("你好，我是程序员高超");
        System.out.println(result);
    }
    @Test
    void chatWithMemory() {
        String result = aiCodeHelperService.chat("你好，我是程序员高超");
        System.out.println(result);
        String result2 = aiCodeHelperService.chat("你好，说出我的名字？");
        System.out.println(result2);
    }

    @Test
    void chatForReport() {
        String userMessage = "你好，我是程序员高超，学习编程8年，请帮我制定学习报告";
        AiCodeHelperService.Report report = aiCodeHelperService.chatForReport(userMessage);
        System.out.println(report);
    }
}