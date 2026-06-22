package com.internship.spring;

import com.internship.spring.config.AppProperties;
import com.internship.spring.service.GreetingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Demonstrates injecting test-specific properties WITHOUT writing them to any .properties file.
 *
 * @TestPropertySource(properties = {...}) injects inline key=value pairs directly into
 * the test's Environment. These override anything from application.properties / profile files.
 *
 * Use case: override a property for a single test without creating a separate file.
 */
@SpringBootTest
@ActiveProfiles("test")
@TestPropertySource(properties = {
    "test.message=Hello from @TestPropertySource!",
    "test.count=42",
    "app.greeting.prefix=Greetings",
    "app.greeting.message=This was overridden inline in the test"
})
class PropertiesInjectionTest {

    // @Value reads inline properties from @TestPropertySource
    @Value("${test.message}")
    private String testMessage;

    @Value("${test.count}")
    private int testCount;

    @Autowired
    private AppProperties appProperties;

    @Autowired
    private GreetingService greetingService;

    @Test
    void inlinePropertiesAreInjectedViaValue() {
        assertThat(testMessage).isEqualTo("Hello from @TestPropertySource!");
        assertThat(testCount).isEqualTo(42);
    }

    @Test
    void inlinePropertiesOverrideConfigurationProperties() {
        // The greeting.prefix was overridden above — @ConfigurationProperties reflects it
        assertThat(appProperties.getGreeting().getPrefix()).isEqualTo("Greetings");
        assertThat(appProperties.getGreeting().getMessage())
            .isEqualTo("This was overridden inline in the test");
    }

    @Test
    void greetingService_usesOverriddenProperties() {
        String greeting = greetingService.greet("World");
        assertThat(greeting).contains("Greetings");
        assertThat(greeting).contains("World");
        assertThat(greeting).contains("This was overridden inline in the test");
    }
}
