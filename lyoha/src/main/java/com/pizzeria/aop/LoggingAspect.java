package com.pizzeria.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;


@Component
@Aspect
public class LoggingAspect {
    

    @Pointcut("execution(* com.pizzeria.config.*Service.*(..))")
    public void serviceMethodPointcut() {}
    

    @Pointcut("execution(* com.pizzeria.components.*.*(..))")
    public void componentMethodPointcut() {}
    

    @Before("serviceMethodPointcut() || componentMethodPointcut()")
    public void logBeforeMethod(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        System.out.println("[AOP BEFORE] Вызов метода: " + className + "." + methodName + "()");
    }
    

    @AfterReturning(pointcut = "serviceMethodPointcut() || componentMethodPointcut()", returning = "result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String resultStr = result != null ? result.toString() : "void";
        System.out.println("[AOP AFTER] Метод " + className + "." + methodName + "() вернул: " + resultStr);
    }
    

    @AfterThrowing(pointcut = "serviceMethodPointcut() || componentMethodPointcut()", throwing = "exception")
    public void logAfterThrowing(JoinPoint joinPoint, Exception exception) {
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        System.out.println("[AOP ERROR] Ошибка в методе " + className + "." + methodName + "(): " + exception.getMessage());
    }
    

    @Around("serviceMethodPointcut() || componentMethodPointcut()")
    public Object logAroundMethod(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        String methodName = proceedingJoinPoint.getSignature().getName();
        String className = proceedingJoinPoint.getTarget().getClass().getSimpleName();
        
        long startTime = System.currentTimeMillis();
        Object result = proceedingJoinPoint.proceed();
        long endTime = System.currentTimeMillis();
        
        long duration = endTime - startTime;
        System.out.println("[AOP TIME] " + className + "." + methodName + "() выполнена за " + duration + "ms");
        
        return result;
    }
    

    public static void logBeanCreation(String beanName, Object bean) {
        System.out.println("[AOP BEAN] ✓ Spring Bean создан: " + beanName + " (" + bean.getClass().getSimpleName() + ")");
    }
}
