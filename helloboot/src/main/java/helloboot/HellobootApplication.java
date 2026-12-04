package helloboot;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.BeansException;
import org.springframework.boot.tomcat.servlet.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.WebServer;
import org.springframework.context.support.GenericApplicationContext;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.context.support.GenericWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import java.io.IOException;

public class HellobootApplication {

	public static void main(String[] args) {
		// 1. 간단하게 익명 클래스로 확장하고 싶은 기능을 넣기
		GenericWebApplicationContext applicationContext = new GenericWebApplicationContext() {
			// hook 기능을 사용해 refresh()를 통한 컨테이너 초기화 도중에 실행할 작업을 추가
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
		applicationContext.registerBean(HelloController.class);
		applicationContext.registerBean(SimpleHelloService.class);
		applicationContext.refresh();


	}
}

