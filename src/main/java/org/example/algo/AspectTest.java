package org.example.algo;


import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class AspectTest {

    @Before("execution(* org.example.algo.*.*(..))")
    public void before(){
        System.out.println("before");
    }


    @Around("execution(* org.example.algo.*.*(..))")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("before");
        Object proceed = joinPoint.proceed();
        System.out.println(proceed);
        System.out.println("after");
        return proceed;
    }
}
