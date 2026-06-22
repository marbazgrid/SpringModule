package com.internship.spring.config;

import com.internship.spring.service.foo.AlternativeFooImpl;
import com.internship.spring.service.foo.Foo;
import com.internship.spring.service.foo.PrimaryFooImpl;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

/**
 * Demonstrates defining multiple beans of the same interface type.
 *
 * Exercise insight: both beans are declared as return type Foo (the interface).
 * If you try to inject by concrete type PrimaryFooImpl, Spring won't find it —
 * the bean was registered as Foo. Injection must match the declared return type.
 *
 * @Primary marks the default bean when no @Qualifier is present.
 * @Qualifier("alternative") selects the second bean explicitly.
 */
@Configuration
public class FooConfig {

    @Bean
    @Primary
    public Foo primaryFoo() {
        return new PrimaryFooImpl();
    }

    @Bean
    @Qualifier("alternative")
    public Foo alternativeFoo() {
        return new AlternativeFooImpl();
    }
}
