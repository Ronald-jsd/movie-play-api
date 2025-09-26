package com.platzi.platzi_play.web.controller;

import com.platzi.platzi_play.domain.service.IPlatziPlayAiService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final String plataform;
    private  final IPlatziPlayAiService IPlatziPlayAiService;

    public HelloController(@Value("${spring.application.name}") String plataform, IPlatziPlayAiService IPlatziPlayAiService) {
        this.IPlatziPlayAiService = IPlatziPlayAiService;
        this.plataform = plataform;
    }

    @GetMapping("/ai")
    public String index() {
        return this.IPlatziPlayAiService.generateGreeting(plataform);
    }
}
