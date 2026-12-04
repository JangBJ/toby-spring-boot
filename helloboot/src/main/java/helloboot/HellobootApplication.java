package helloboot;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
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

		// 2. DispatcherServlet은 web환경에서 쓰이기에 GenericWebApplicationContext로 생성해줘야함
		GenericWebApplicationContext applicationContext = new GenericWebApplicationContext();
		applicationContext.registerBean(HelloController.class);
		applicationContext.registerBean(SimpleHelloService.class);
		applicationContext.refresh();

		TomcatServletWebServerFactory serverFactory = new TomcatServletWebServerFactory();
		WebServer webServer = serverFactory.getWebServer(
				servletContext -> {
					// 1. 기존에 구현으로 만든 서블릿을 DispatcherServlet으로 변경
					servletContext.addServlet("dispatcherServlet",
							new DispatcherServlet(applicationContext)

					).addMapping("/*"); // 서블릿과 매핑할 경로
        });
		webServer.start();
	}

	// 응답 메서드
	private static void helloSpringRes(HttpServletResponse resp, String ret) throws IOException {
		resp.setContentType(MediaType.TEXT_PLAIN_VALUE);
		resp.getWriter().println(ret);
	}
}

