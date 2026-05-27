package com.formacionjuan.springboot.app.aop.service;

public interface GreetingInterface {
    String sayHello(String person, String phrase);
    String sayHelloError(String person, String phrase);
}
