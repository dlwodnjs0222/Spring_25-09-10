package aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;

@Aspect
public class SimpleLoginAspect {
	
	@Pointcut("execution(* aspect.SimpleSevice.doSomething(..) )")
	public void bef_aft() {
		
	}
	
	@Before("bef_aft()")
	public void before() {
		System.out.println("[AOP] 메서드 실행 전: before advice");
	}
	
	@After("bef_aft()")
	public void after() {
		System.out.println("[AOP] 메서드 실행 후: after advice");
	}
	
	@Around("execution(* aspect.SimpleSevice.doSomething(..) )")
	public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
		long start = System.nanoTime();
		
		System.out.println("[AOP] 메서드 실행 전");
		
		Object result = joinPoint.proceed();
		
		System.out.println("[AOP] 메서드 실행 후");
		
		long end = System.nanoTime();
		long duration = end - start;
		
		System.out.printf("[AOP] 실행 시간: %,d ns\n", duration);
		
		return result;
	}
}
