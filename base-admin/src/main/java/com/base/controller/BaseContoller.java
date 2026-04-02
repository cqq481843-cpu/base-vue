package com.base.controller;


import com.base.service.TechAssistant;
import com.base.service.TechAssistant2;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;


@RestController
@RequestMapping("/base")
@RequiredArgsConstructor
@Tag(name = "基础控制器",description = "用于性能测试、方法测试等")
public class BaseContoller {
    private final TechAssistant2 assistant2;
    private final TechAssistant assistant;

    @GetMapping( value = "/ask2",produces = "text/html;charset=UTF-8")
    public String ask2(@RequestParam("question") String question){
        return assistant2.ask(question);
    }
    @GetMapping( value = "/ask",produces = "text/html;charset=UTF-8" )
    public Flux<String> ask(@RequestParam("question") String question){
        return assistant.ask(question);
    }
}
