package helloboot;

import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.client.RestTestClient;

import static org.assertj.core.api.Assertions.assertThat;

public class HelloApiTest {

    @Test
    void helloApi(){
        // localhost:8080/hello?name=Spring
        // 강의에선 TestRestTemplat을 사용하지만 Spring boot 4.2.0부터 폐기 예정임
        RestTestClient restClient = RestTestClient.bindToServer()
                .baseUrl("http://localhost:8080")
                .build();

        restClient.get().uri("/app/hello?name={name}", "Spring")
                .exchange()
                .expectStatus()
                .isOk()
                .expectHeader().contentTypeCompatibleWith(MediaType.TEXT_PLAIN)
                .expectBody(String.class)
                .value(body -> assertThat(body).isEqualTo("*Hello Spring*"));
    }


    @Test
    void failHelloApi(){
        RestTestClient restClient = RestTestClient.bindToServer()
                .baseUrl("http://localhost:8080")
                .build();

        restClient.get().uri("/hello?name=")
                .exchange()
                .expectStatus()
                .is5xxServerError()
                .expectBody(String.class);
    }
}
