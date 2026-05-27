package com.formacionjuan.springboot.app.aop.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;

import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Order(2)
@Aspect
@Component
public class GreetingAspect {
    private static final Logger logger = LoggerFactory.getLogger(GreetingAspect.class);



    @Before("GreetinServicepointCuts.GreetingLoggerAspectPointCut()")
    public void loggerBefore(JoinPoint joinPoint){
        String method = joinPoint.getSignature().getName();
        String args = Arrays.toString(joinPoint.getArgs());

        logger.info("Antes: " + method + " Con los argumentos: " + args);
    }

    @After("GreetinServicepointCuts.GreetingLoggerAspectPointCut()")
    public void loggerAfter(JoinPoint joinPoint){
        String method = joinPoint.getSignature().getName();
        String args = Arrays.toString(joinPoint.getArgs());

        logger.info("Despues: " + method + " Con los argumentos: " + args);
    }

    @AfterReturning("GreetinServicepointCuts.GreetingLoggerAspectPointCut()")
    public void loggerAfterReturning(JoinPoint joinPoint){
        String method = joinPoint.getSignature().getName();
        String args = Arrays.toString(joinPoint.getArgs());

        logger.info("Despues de retornar: " + method + " Con los argumentos: " + args);
    }

    @AfterThrowing("GreetinServicepointCuts.GreetingLoggerAspectPointCut()")
    public void loggerAfterThrowing(JoinPoint joinPoint){
        String method = joinPoint.getSignature().getName();
        String args = Arrays.toString(joinPoint.getArgs());

        logger.info("Despues de retornar con error: " + method + " Con los argumentos: " + args);
    }

    @Around("GreetinServicepointCuts.GreetingLoggerAspectPointCut()")
    public Object loggerAround(ProceedingJoinPoint joinPoint) throws Throwable {
        String method = joinPoint.getSignature().getName();
        String args = Arrays.toString(joinPoint.getArgs());
        Object result = null;

        try{
            logger.info("Antes de ejecutar el metodo: " + method + "() en el around");
            result = joinPoint.proceed();
            logger.info("Despues de ejecutar el metodo: " + method + "() en el around");
            return result;
        } catch (Throwable e){
            logger.error("Hubo un error en la llamada de metodo: " + method + "()");
            throw e;
        }
    }


}
