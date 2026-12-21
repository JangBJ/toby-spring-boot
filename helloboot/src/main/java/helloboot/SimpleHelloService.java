package helloboot;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class SimpleHelloService implements HelloService {

    private final HelloRepository helloRepository;
    private final HelloService helloService;

    public SimpleHelloService(HelloRepository helloRepository, @Qualifier("helloDecorator") HelloService helloService) {
        this.helloRepository = helloRepository;
        this.helloService = helloService;
    }

    @Override
    public String sayHello(String name){
        helloRepository.increaseCount(name);

        return "Hello " + name;
    }

    @Override
    public int countOf(String name) {
        return helloService.countOf(name);
    }


}
