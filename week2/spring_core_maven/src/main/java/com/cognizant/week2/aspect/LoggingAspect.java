package com.cognizant.week2.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

@Aspect
@org.springframework.stereotype.Component
public class LoggingAspect {

    @Before("execution(* com.cognizant.week2.service.BookService.*(..))")
    public void logBeforeServiceCall() {
        System.out.println("[Spring AOP Aspect] @Before: Method call initiated in BookService.");
    }

    @Around("execution(* com.cognizant.week2.service.BookService.*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        System.out.println("[Spring AOP Aspect] @Around: Starting method " + joinPoint.getSignature().getName());
        
        Object proceed = joinPoint.proceed();
        
        long executionTime = System.currentTimeMillis() - start;
        System.out.println("[Spring AOP Aspect] @Around: Method " + joinPoint.getSignature().getName() + " executed in " + executionTime + "ms");
        return proceed;
    }
}
