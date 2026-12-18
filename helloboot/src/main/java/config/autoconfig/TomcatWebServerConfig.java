package config.autoconfig;

import config.ConditionalMyOnClass;
import config.MyAutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingClass;
import org.springframework.boot.tomcat.servlet.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.servlet.ServletWebServerFactory;
import org.springframework.context.annotation.Bean;

@MyAutoConfiguration
@ConditionalMyOnClass("org.apache.catalina.startup.Tomcat")
public class TomcatWebServerConfig {

    @Bean("tomcatWebServerFactory")
    @ConditionalOnMissingClass  // 클래스 레벨 통과 후 해당 메서드의 반환타입같은 빈이 사용자가 직접 등록한게 있지 체크후 없으면 해당 빈을 등록하도록
    public ServletWebServerFactory serverFactory(){
        return new TomcatServletWebServerFactory();
    }
}
