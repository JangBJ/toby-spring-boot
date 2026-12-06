package helloboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.tomcat.servlet.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.servlet.ServletWebServerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.DispatcherServlet;

import javax.swing.*;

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
		SpringApplication.run(HellobootApplication.class, args);
	}


}