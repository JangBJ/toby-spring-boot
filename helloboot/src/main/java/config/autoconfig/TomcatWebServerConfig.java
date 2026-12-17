package config.autoconfig;

import config.MyAutoConfiguration;
import org.springframework.boot.tomcat.servlet.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.servlet.ServletWebServerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@MyAutoConfiguration
public class TomcatWebServerConfig {

    // 빈의 이름은 기본적으로 해당 메서드명을 따라감
    // 그래서 우리는 Jetty와 Tomcat 두개를 가지기 때문에 이름을 직접 부여
    @Bean("tocatWebServerFactory")
    public ServletWebServerFactory serverFactory(){
        return new TomcatServletWebServerFactory();
    }
}
