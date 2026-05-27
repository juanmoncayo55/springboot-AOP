package com.formacionjuan.springboot.app.aop.service;

import org.springframework.stereotype.Service;

@Service
public class GreatinServiceImpl implements GreetingInterface{

    @Override
    public String sayHello(String person, String phrase) {
        String greeating = phrase + " " + person;
        System.out.println(greeating);
        return greeating;
    }

    @Override
    public String sayHelloError(String person, String phrase) {
        throw new RuntimeException("Hubo un error");
    }
}
