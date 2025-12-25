package com.kss.learn.springaop.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

    //@Pointcut("execution(* com.kss.learn.springaop.service.ProductService.getProduct(..))")
    //@Pointcut("within(com.kss.learn.springaop.service.ProductService)")
    //@Pointcut("@within(org.springframework.stereotype.Service)")
    //@Pointcut("@annotation(org.springframework.web.bind.annotation.GetMapping)")
    //@Pointcut("target(com.kss.learn.springaop.service.ProductService)")
    //@Pointcut("@target(org.springframework.stereotype.Service)")
    @Pointcut("within(com.kss.learn.springaop.service.ProductService) && @within(org.springframework.stereotype.Service)")
    private void anyOldTransfer(){}

    //@Before("execution(* com.kss.learn.springaop.service.ProductService.getProduct(..))")
    //@After("execution(* com.kss.learn.springaop.service.ProductService.getProduct(..))")
    //@Around("execution(* com.kss.learn.springaop.service.ProductService.getProduct(..))")
    @Around("anyOldTransfer()")
    public Object log(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("Aspect Log Called");

        // Method or Join Point Call
        Object result = joinPoint.proceed();

        System.out.println("Aspect Log Called");

        return result;
    }

}