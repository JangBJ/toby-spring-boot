package helloboot;

import org.springframework.beans.BeansException;
import org.springframework.boot.tomcat.servlet.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.WebServer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

// Spring 컨테이너가 해당 클래스가 Bean 객체들을 가진 클래스임을 알려주는 어노테이션 붙여야함
// 여기서 중요한건 @Configuration은 빈 팩터리 메서드를 가지는것 뿐만 아니라 애플리케이션 구성에 중요한 정보들을 많이 넣을 수 있음
@Configuration
public class HellobootApplication {
	// 팩토리 메서드 생성(빈 등록용도)
	@Bean
	public HelloController helloController(HelloService helloService) {
		return new HelloController(helloService);
	}

	// 팩토리 메서드 생성(빈 등록용도)
	// 반환 타입을 SimpleHelloService라고 해도되지만 인터페이스로 DI 적용이 되었기 떄문에 HelloService라고 하(실무에서 실수방지)
	@Bean
	public HelloService helloService(){
		return new SimpleHelloService();
	}


	public static void main(String[] args) {
		// 어노테이션 적용 여부를 알기위해 AnnotationConfigWebApplicationContext로 변경
		AnnotationConfigWebApplicationContext applicationContext = new AnnotationConfigWebApplicationContext() {
			@Override
			protected void onRefresh() throws BeansException {
				super.onRefresh();

				TomcatServletWebServerFactory serverFactory = new TomcatServletWebServerFactory();
				WebServer webServer = serverFactory.getWebServer(
						servletContext -> {
							servletContext.addServlet("dispatcherServlet",
									new DispatcherServlet(this)
							).addMapping("/*");
						});
				webServer.start();
			}
		};
		applicationContext.register(HellobootApplication.class);
		applicationContext.refresh();
	}
}

