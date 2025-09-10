package aspect;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

	public static void main(String[] args) {
		
		AnnotationConfigApplicationContext ctx =
				new AnnotationConfigApplicationContext(AppCtx.class);
		
		SimpleSevice sevice = ctx.getBean(SimpleSevice.class);
		sevice.doSomething();
		
		ctx.close();
	}

}
