package com.internship.spring;

import com.internship.spring.demo.CounterBean;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Demonstrates the Dirty Context problem.
 *
 * Problem:  Spring caches the application context between tests. A singleton bean
 *           modified in test1 is still modified in test2 — tests are NOT isolated.
 *
 * Solution: @DirtiesContext forces a context refresh after a test,
 *           so subsequent tests get a fresh application context and clean beans.
 *
 * Run this test class to see the output and understand context caching behaviour.
 */
@SpringBootTest
@ActiveProfiles("test")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class DirtyContextDemoTest {

    @Autowired
    private CounterBean counterBean;

    // ── Part 1: Dirty context (no protection) ────────────────────────────────

    @Test
    @Order(1)
    void test1_incrementsCounterTwice() {
        counterBean.increment();
        counterBean.increment();
        // Counter is now 2 inside the shared context
        assertThat(counterBean.getCount()).isEqualTo(2);
        System.out.println("[test1] counter = " + counterBean.getCount() + " (dirty state left in context)");
    }

    @Test
    @Order(2)
    void test2_seesDirtyState_fromTest1() {
        // WITHOUT any isolation, the counter is still 2 from test1.
        // If we had written assertThat(counter).isEqualTo(0) it would FAIL — dirty context bug.
        System.out.println("[test2] counter = " + counterBean.getCount()
                + " — dirty! Expected 0 but previous test left it at 2");
        assertThat(counterBean.getCount()).isEqualTo(2); // passes, proving dirty context
    }

    // ── Part 2: Fix with @DirtiesContext ────────────────────────────────────

    @Test
    @Order(3)
    @DirtiesContext(methodMode = DirtiesContext.MethodMode.AFTER_METHOD)
    void test3_dirtiesContext_marksContextForRefresh() {
        counterBean.increment();
        System.out.println("[test3] counter = " + counterBean.getCount()
                + " — @DirtiesContext will refresh context AFTER this test");
        assertThat(counterBean.getCount()).isEqualTo(3);
    }

    @Test
    @Order(4)
    void test4_freshContext_counterIsZero() {
        // After @DirtiesContext in test3, Spring created a new application context.
        // CounterBean is a new instance with counter = 0.
        System.out.println("[test4] counter = " + counterBean.getCount()
                + " — fresh context from @DirtiesContext, counter reset to 0");
        assertThat(counterBean.getCount()).isEqualTo(0);
    }
}
