package org.example.aicodehelper;

import dev.langchain4j.data.message.ImageContent;
import dev.langchain4j.data.message.TextContent;
import dev.langchain4j.data.message.UserMessage;
import jakarta.annotation.Resource;
import org.example.aicodehelper.aicodehelper.ai.AicodeHelper;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AiCodeHelperApplicationTests {
    @Resource
    private AicodeHelper aicodeHelper;
    @Test
    void contextLoads() {
    }

    @Test
    void chat() {
        aicodeHelper.chat("你好，我是程序员高超");
    }

    @Test
    void chatWithMessage() {
        UserMessage userMessage = UserMessage.from(
                TextContent.from("描述图片"),
                ImageContent.from("https://www.codefather.cn/logo.png")
        );
        aicodeHelper.chatWithMessage(userMessage);
    }
}
