package helloboot;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.boot.tomcat.servlet.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.WebServer;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

import java.io.IOException;

public class HellobootApplication {

	public static void main(String[] args) {
		TomcatServletWebServerFactory serverFactory = new TomcatServletWebServerFactory();
		WebServer webServer = serverFactory.getWebServer(
				servletContext -> {
					// 1. REST API 처리 대신 직접 생성
					HelloController helloController = new HelloController();

					servletContext.addServlet("hello", new HttpServlet() {
						@Override
						protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
							// 공통 기능(처리)로직은 FrontController에서 해야함.
							if(req.getRequestURI().equals("/hello")
									&& req.getMethod().equals(HttpMethod.GET.name())){
								String name = req.getParameter("name");

								// 2. 메서드 호출
								String ret = helloController.hello(name);

								helloSpringRes(resp, ret);
							}
							else if(req.getRequestURI().equals("/user")){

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
		resp.setStatus(HttpStatus.OK.value());
		resp.setHeader(HttpHeaders.CONTENT_TYPE, MediaType.TEXT_PLAIN_VALUE);
		resp.getWriter().println(ret);
	}
}

