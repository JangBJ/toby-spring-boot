package helloboot;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
// 해당 에노테이션은 이 클래스(빈)을 우선으로 사용하라는
@Primary
public class HelloDecorator implements HelloService{

    private final HelloService helloService;

     public HelloDecorator(HelloService helloService) {
        this.helloService = helloService;
    }


    @Override
    public String sayHello(String name) {
        return "*" + helloService.sayHello(name) + "*";
    }

    @Override
    public int countOf(String name) {
        return helloService.countOf(name);
    }
}
