package com.spring.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AspectClass{
	
	@Pointcut("execution(* com.spring.service.*.*(..))")
	public void service() {}
	
	@Before("service()")
	public void beforeInvoke() {
		System.out.println("Advice Before Invoke");
	}
	
	@After("service()")
	public void afterInvoke() {
		System.out.println("Adivce After Invoke");
	}
	
	@AfterReturning("service()")
	public void afterReturn() {
		System.out.println("Method Executed Successfully : AfterReturning");
	}
	
	@AfterThrowing("service()")
	public void afterThorwing() {
		System.out.println("Method if error happerns afterthrowing");
	}
	
	@Around("service()")
	public Object aroundInvoke(ProceedingJoinPoint pjp) throws Throwable {
		System.out.println("Inside Around Method Before"); 
		Object obj = pjp.proceed(); // calls real method
		System.out.println("Inside Around Method After");
		
		return obj;
	}
	
	
}