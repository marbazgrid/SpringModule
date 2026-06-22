package com.internship.spring;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Smoke test: verifies the entire application context loads without errors.
 * If any bean wiring, @ConfigurationProperties binding, or autoconfiguration fails,
 * this test catches it immediately.
 */
@SpringBootTest
@ActiveProfiles("test")
class SpringModuleApplicationTests {

    @Test
    void contextLoads() {
        // If the context fails to load, this test fails with a detailed error
    }
}
