package com.mycompany.chapater6aop;

import java.util.Arrays;
import java.util.logging.Logger;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoginAspect {

    private Logger logger = Logger.getLogger(LoginAspect.class.getName());
    
    // basic Aspect
//    @Around("execution(* com.mycompany.chapater6aop.*.*(..))")
//    public Object log(ProceedingJoinPoint joinPoint) throws Throwable {
//        
//        logger.info("Method will execute: ");
//        Object result = joinPoint.proceed();
//        logger.info("Method executed: ");
//        return result;
//    }
    
    // Method Parameters 
    
    @Around("execution(* com.mycompany.chapater6aop.*.*(..))")
    
    public Object log(ProceedingJoinPoint joinPoint) throws Throwable { 
    
    String Methodname = joinPoint.getSignature().getName();  
    
    Object[] arguments = joinPoint.getArgs();
    
    logger.info("MethodName: "+Methodname +"Parameters :" + Arrays.asList(arguments) + "Will Execute");
    
    Object returnvalue = joinPoint.proceed();
    
    logger.info("Method executed :" + returnvalue);
    
    return returnvalue;
    
    }
}
