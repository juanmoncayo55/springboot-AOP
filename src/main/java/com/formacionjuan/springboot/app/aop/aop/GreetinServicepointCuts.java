package com.formacionjuan.springboot.app.aop.aop;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class GreetinServicepointCuts {
    @Pointcut("execution(* com.formacionjuan.springboot.app.aop.service.GreetingInterface.*(..))")
    public void GreetingFooAspectLoggerPointCut(){}

    @Pointcut("execution(* com.formacionjuan.springboot.app.aop.service.GreetingInterface.*(..))")
    public void GreetingLoggerAspectPointCut(){}
}
