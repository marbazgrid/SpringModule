package com.internship.spring.service.foo;

public class AlternativeFooImpl implements Foo {

    @Override
    public String doSomething() {
        return "AlternativeFooImpl executed doSomething()";
    }

    @Override
    public String getDescription() {
        return "I am the ALTERNATIVE Foo — only injected when @Qualifier(\"alternative\") is used";
    }
}
