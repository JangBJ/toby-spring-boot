package study;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

public class ConfigrationTest {

    // springContainer의 구성정보로 사용안함
    @Test
    void notUseSpringConfiguration(){
        MyConfig myConfig = new MyConfig();

        Bean1 bean1 = myConfig.bean1();
        Bean2 bean2 = myConfig.bean2();

        Assertions.assertThat(bean1.common).isSameAs(bean2.common);
    }

    // springContainer의 구성정보로 사용(싱글톤이라 같은 걸로 인식)
    @Test
    void springConfiguration(){
        AnnotationConfigApplicationContext ac = new AnnotationConfigApplicationContext();

        ac.register(MyConfig.class);
        ac.refresh();

        Bean1 bean1 = ac.getBean(Bean1.class);
        Bean2 bean2 = ac.getBean(Bean2.class);

        Assertions.assertThat(bean1.common).isSameAs(bean2.common);
    }

    // proxy 동작 원리 테스트
    @Test
    void proxyCommonMethod(){
        MyConfigProxy myConfigProxy = new MyConfigProxy();

        Bean1 bean1 = myConfigProxy.bean1();
        Bean2 bean2 = myConfigProxy.bean2();

        Assertions.assertThat(bean1.common).isSameAs(bean2.common);
    }

    static class MyConfigProxy extends MyConfig{
        private Common common;

        @Override
        Common common() {
            if(this.common == null) this.common = super.common();

            return this.common;
        }
    }


    @Configuration
    static class MyConfig{
        @Bean
        Common common() {
            return new Common();
        }

        @Bean
        Bean1 bean1(){
            return new Bean1(common());
        }

        @Bean
        Bean2 bean2(){
            return new Bean2(common());
        }
    }

    static class Bean1 {
        private final Common common;

        Bean1(Common common){
            this.common = common;
        }
    }

    static class Bean2 {
        private final Common common;

        Bean2(Common common){
            this.common = common;
        }
    }

    static class Common {

    }

    // Bean 1, Bean 2
}
