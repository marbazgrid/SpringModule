package com.internship.spring.demo;

import org.springframework.stereotype.Component;

/**
 * Simple stateful bean used only to demonstrate dirty context in tests.
 * A singleton bean whose state persists across tests in the same context.
 */
@Component
public class CounterBean {

    private int counter = 0;

    public void increment() { counter++; }
    public int getCount() { return counter; }
}
