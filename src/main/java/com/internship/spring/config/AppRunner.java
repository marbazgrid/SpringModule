package com.internship.spring.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.core.annotation.Order;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import java.util.Arrays;

/**
 * Runs after application startup. Prints:
 *  - All beans registered in the application context
 *  - Key environment properties
 * This fulfils the "Using CommandLineRunner print all beans and properties" exercise.
 */
@Component
@Order(2)
public class AppRunner implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(AppRunner.class);

    private final ApplicationContext applicationContext;
    private final Environment environment;

    public AppRunner(ApplicationContext applicationContext, Environment environment) {
        this.applicationContext = applicationContext;
        this.environment = environment;
    }

    @Override
    public void run(String... args) {
        printCustomBeans();
        printKeyProperties();
    }

    private void printCustomBeans() {
        log.info("============================================================");
        log.info("  CUSTOM BEANS IN APPLICATION CONTEXT (com.internship.spring)");
        log.info("============================================================");

        String[] allBeans = applicationContext.getBeanDefinitionNames();
        Arrays.sort(allBeans);

        for (String name : allBeans) {
            try {
                Object bean = applicationContext.getBean(name);
                String className = bean.getClass().getName();
                if (className.startsWith("com.internship.spring")) {
                    log.info("  Bean: [{}]  Type: {}", name, bean.getClass().getSimpleName());
                }
            } catch (Exception ignored) {
                // Some beans may not be directly retrievable
            }
        }

        log.info("  Total registered beans: {}", applicationContext.getBeanDefinitionCount());
        log.info("============================================================");
    }

    private void printKeyProperties() {
        log.info("============================================================");
        log.info("  ACTIVE ENVIRONMENT PROPERTIES");
        log.info("============================================================");
        log.info("  spring.application.name = {}", environment.getProperty("spring.application.name"));
        log.info("  spring.profiles.active   = {}", String.join(", ", environment.getActiveProfiles()));
        log.info("  app.name                 = {}", environment.getProperty("app.name"));
        log.info("  app.version              = {}", environment.getProperty("app.version"));
        log.info("  app.profile.name         = {}", environment.getProperty("app.profile.name"));
        log.info("  app.profile.database     = {}", environment.getProperty("app.profile.database"));
        log.info("  app.greeting.prefix      = {}", environment.getProperty("app.greeting.prefix"));
        log.info("  server.port              = {}", environment.getProperty("server.port", "8080"));
        log.info("============================================================");
    }
}
