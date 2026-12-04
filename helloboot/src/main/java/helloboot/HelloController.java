package helloboot;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
@RequestMapping
public class HelloController {

    // 재할당 못하게 final을 사용
    private final HelloService helloService;

    // 이렇게 HelloSerivce 즉 인터페이스로 생성자를 만들면 해당 구현체들이 있는지 Bean을 탐색하고 찾으면 해당 구현체를 사용
    // 그럼 구현체가 여러개 이면 어떤결과인가?
    public HelloController(HelloService helloService){
        this.helloService = helloService;
    }

    @GetMapping("/hello")
    public String hello(String name){
        return helloService.sayHello(Objects.requireNonNull(name));
    }
}
