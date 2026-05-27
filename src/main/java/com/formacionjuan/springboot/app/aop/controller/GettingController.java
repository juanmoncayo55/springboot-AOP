package com.formacionjuan.springboot.app.aop.controller;

import com.formacionjuan.springboot.app.aop.service.GreetingInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;

@RestController
public class GettingController {

    @Autowired
    private GreetingInterface greetingService;

    @GetMapping("/greatting")
    public ResponseEntity<?> greatting(){
        return ResponseEntity.ok(Collections.singletonMap("greatt", greetingService.sayHello("Juan", "Hola compa")));
    }

    @GetMapping("/greatting-error")
    public ResponseEntity<?> greattingError(){
        return ResponseEntity.ok(Collections.singletonMap("greatt", greetingService.sayHelloError("Juan", "Hola compa")));
    }
}
