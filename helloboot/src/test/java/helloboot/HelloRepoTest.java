package helloboot;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
public class HelloRepoTest {

    @Autowired
    HelloRepository helloRepository;

    @Autowired
    JdbcTemplate jdbcTemplate;

    @BeforeEach
    void init(){
        jdbcTemplate.execute("create table if not exists hello(name varchar(50) primary key, count int)");
    }

    @Test
    void findHelloFailed(){
        Assertions.assertThat(helloRepository.findHello("BJ")).isNull();
    }

    @Test
    void increaseCount() {
        helloRepository.increaseCount("BJ");
        Assertions.assertThat(helloRepository.countOf("BJ")).isEqualTo(1);

        helloRepository.increaseCount("BJ");
        Assertions.assertThat(helloRepository.countOf("BJ")).isEqualTo(2);
    }
}
