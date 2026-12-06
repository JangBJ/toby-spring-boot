package helloboot;

import org.springframework.beans.BeansException;
import org.springframework.boot.tomcat.servlet.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.WebServer;
import org.springframework.boot.web.server.servlet.ServletWebServerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

// Component가 붙은 클래스들을 다 빈으로 등록함
@ComponentScan
@Configuration
public class HellobootApplication {

	// Bean 등록
	@Bean
	public ServletWebServerFactory serverFactory(){
		return new TomcatServletWebServerFactory();
	}

	// Bean 등록
	@Bean
	public DispatcherServlet dispatcherServlet(){
		return new DispatcherServlet();
	}

	public static void main(String[] args) {
		run(HellobootApplication.class, args);
	}

	private static void run(Class<?> applicationClass, String... args) {
		AnnotationConfigWebApplicationContext applicationContext = new AnnotationConfigWebApplicationContext() {
			@Override
			protected void onRefresh() throws BeansException {
				super.onRefresh();

				// 등록된 빈을 사용하기
				ServletWebServerFactory serverFactory = this.getBean(ServletWebServerFactory.class);
				DispatcherServlet dispatcherServlet = this.getBean(DispatcherServlet.class);

				// Spirng 컨테이너 지정해주기
				// Bean 등록할때 매개변수로 못줬으니까 여기서 메서드로 지정해줘야함
				dispatcherServlet.setApplicationContext(this);

				WebServer webServer = serverFactory.getWebServer(
						servletContext -> {
							servletContext.addServlet("dispatcherServlet",
									new DispatcherServlet(this)
							).addMapping("/*");
						});
				webServer.start();
			}
		};
		applicationContext.register(applicationClass);
		applicationContext.refresh();
	}
}