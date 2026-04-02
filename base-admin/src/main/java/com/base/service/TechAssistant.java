package com.base.service;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;
import dev.langchain4j.service.spring.AiServicesAutoConfig;
import reactor.core.publisher.Flux;

@AiService(
        wiringMode = AiServiceWiringMode.EXPLICIT,
        streamingChatModel = "ollamaStreamingChatModel"
)
public interface TechAssistant {

    // @SystemMessage 用于设定 AI 的人设或全局指令
    @SystemMessage("你是一个资深的 Java 架构师，请用简练、专业的中文解答用户的技术问题。")
    Flux<String> ask(String userMessage);
}
