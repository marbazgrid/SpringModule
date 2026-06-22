package com.internship.spring.service.foo;

public class PrimaryFooImpl implements Foo {

    @Override
    public String doSomething() {
        return "PrimaryFooImpl executed doSomething()";
    }

    @Override
    public String getDescription() {
        return "I am the PRIMARY Foo — injected automatically when no @Qualifier is specified";
    }
}
