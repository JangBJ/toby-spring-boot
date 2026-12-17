package config.autoconfig;

import config.MyAutoConfiguration;
import org.springframework.boot.jetty.servlet.JettyServletWebServerFactory;
import org.springframework.boot.web.server.servlet.ServletWebServerFactory;
import org.springframework.context.annotation.Bean;

@MyAutoConfiguration
public class JettyWebServerConfig {

    // 빈의 이름은 기본적으로 해당 메서드명을 따라감
    // 그래서 우리는 Jetty와 Tomcat 두개를 가지기 때문에 이름을 직접 부여
    @Bean("jettyWebServerFactory")
    public ServletWebServerFactory serverFactory(){
        return new JettyServletWebServerFactory();
    }
}
