package helloboot;

import org.springframework.stereotype.Component;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// 어노테이션이 언제까지 유지 될 것인가?
@Retention(RetentionPolicy.RUNTIME)
// 어노테이션 적용 대상
@Target(ElementType.TYPE)
@Component
public @interface MyComponent {
}
