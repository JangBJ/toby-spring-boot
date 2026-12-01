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

import java.io.IOException;

public class HellobootApplication {

	public static void main(String[] args) {

		// 1. ApplicationContext로 컨테이너 만들어주기
		GenericApplicationContext applicationContext = new GenericApplicationContext();
		// 2. bean class 등록해주기
		applicationContext.registerBean(HelloController.class);
		// 3. 컨테이너 초기화
		applicationContext.refresh();

		TomcatServletWebServerFactory serverFactory = new TomcatServletWebServerFactory();
		WebServer webServer = serverFactory.getWebServer(
				servletContext -> {

					servletContext.addServlet("hello", new HttpServlet() {
						@Override
						protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
							// 공통 기능(처리)로직은 FrontController에서 해야함.
							if(req.getRequestURI().equals("/hello")
									&& req.getMethod().equals(HttpMethod.GET.name())){
								String name = req.getParameter("name");

								HelloController helloController = applicationContext
										.getBean(HelloController.class);
								String ret = helloController.hello(name);

								helloSpringRes(resp, ret);
							}
							else {
								resp.setStatus(HttpStatus.NOT_FOUND.value());
							}
						}
					}).addMapping("/*"); // 서블릿과 매핑할 경로
        });
		webServer.start();
	}

	// 응답 메서드
	private static void helloSpringRes(HttpServletResponse resp, String ret) throws IOException {
		resp.setContentType(MediaType.TEXT_PLAIN_VALUE);
		resp.getWriter().println(ret);
	}
}

