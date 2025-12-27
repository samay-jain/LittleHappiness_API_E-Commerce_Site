package com.endava.littlehappiness.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Aspect
@Slf4j
@Component
public class GeneralInterceptorAspect {
    
    @Pointcut("execution(* com.endava.littlehappiness.controller..*(..))")
    public void pointCutForControllers() {}

    @Pointcut("execution(* com.endava.littlehappiness.service.impl..*(..))")
    public void pointCutForServices() {}

    @Pointcut("execution(* com.endava.littlehappiness.repositories..*(..))")
    public void pointCutForRepository() {}

    @Before("pointCutForControllers() || pointCutForServices() || pointCutForRepository()")
    public void logBeforeMethod(JoinPoint joinPoint) {
        log.info("Entering: {}.{}() with arguments: [PROTECTED]",
                 joinPoint.getTarget().getClass().getSimpleName(),
                 joinPoint.getSignature().getName());
    }

    @AfterReturning(pointcut = "pointCutForControllers()", returning = "result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        log.info("Exiting: {}.{}() with result: {}",
                 joinPoint.getTarget().getClass().getSimpleName(),
                 joinPoint.getSignature().getName());
    }

    @AfterThrowing(pointcut = "pointCutForControllers() || pointCutForServices() || pointCutForRepository()", throwing = "ex")
    public void logAfterThrowing(JoinPoint joinPoint, Exception ex) {
        log.error("Exception in: {}.{}() - Message: {}",
                  joinPoint.getTarget().getClass().getSimpleName(),
                  joinPoint.getSignature().getName(),
                  ex.getMessage(), ex);
    }
}