package com.example.my_springboot_app;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AOP {
    
    private static final Logger logger = LoggerFactory.getLogger(AOP.class);

    @Before("execution(* com.example.my_springboot_app..*.*(..))")
    public void beforeLogger(JoinPoint joinPoint){
        logger.info("\nBefore Logger Called {} ", joinPoint.getSignature().getName());
    }

    @AfterThrowing(pointcut = "execution(* com.example.my_springboot_app..*.*(..))", throwing="ex")
    public void errLogger(JoinPoint joinPoint, Exception ex){
        logger.error("\nException Logger Called {}:{}\n ", joinPoint.getSignature().getName(), ex.toString());
    }
}
