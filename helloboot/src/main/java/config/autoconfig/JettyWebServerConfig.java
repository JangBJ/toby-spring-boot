package config.autoconfig;

import config.MyAutoConfiguration;
import org.springframework.boot.jetty.servlet.JettyServletWebServerFactory;
import org.springframework.boot.web.server.servlet.ServletWebServerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Condition;
import org.springframework.context.annotation.ConditionContext;
import org.springframework.context.annotation.Conditional;
import org.springframework.core.type.AnnotatedTypeMetadata;
import org.springframework.util.ClassUtils;

@MyAutoConfiguration
@Conditional({JettyWebServerConfig.JettyCondition.class}) // 해당 웹서블릿이 동작하는 조건을 이용
public class JettyWebServerConfig {

    // 빈의 이름은 기본적으로 해당 메서드명을 따라감
    // 그래서 우리는 Jetty와 Tomcat 두개를 가지기 때문에 이름을 직접 부여
    @Bean("jettyWebServerFactory")
    public ServletWebServerFactory serverFactory(){
        return new JettyServletWebServerFactory();
    }

    static class JettyCondition implements Condition {

        // 조건 매치
        @Override
        public boolean matches(ConditionContext context, AnnotatedTypeMetadata metadata) {
            return ClassUtils.isPresent("org.eclipse.jetty.server.Server",
                    context.getClassLoader());
        }
    }
}
