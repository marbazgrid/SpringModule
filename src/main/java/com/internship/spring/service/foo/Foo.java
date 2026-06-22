package com.internship.spring.service.foo;

/**
 * IoC/DI Exercise: interface whose implementations are wired by Spring.
 * Both PrimaryFooImpl and AlternativeFooImpl implement this interface.
 * FooConfig registers them with @Primary / @Qualifier so the same type
 * can be injected in different ways.
 */
public interface Foo {

    String doSomething();

    String getDescription();
}
