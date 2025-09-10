package aspect;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@EnableAspectJAutoProxy
public class AppCtx {

	@Bean
	public SimpleSevice simpleSevice() {
		return new SimpleSevice();
	}
	
	@Bean
	public SimpleLoginAspect simpleLoginAspect() {
		return new SimpleLoginAspect();
	}
}
