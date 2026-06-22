package com.internship.spring.controller;

import com.internship.spring.config.AppProperties;
import org.springframework.context.ApplicationContext;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

/**
 * Exposes Spring context information via REST — useful for demos to mentors.
 *
 * Endpoints:
 *   GET /api/info/beans       — all custom beans (com.internship.spring)
 *   GET /api/info/properties  — app properties bound by @ConfigurationProperties
 *   GET /api/info/profile     — active profile and database info
 *   GET /api/info/environment — key Spring environment values
 */
@RestController
@RequestMapping("/api/info")
public class InfoController {

    private final ApplicationContext applicationContext;
    private final Environment environment;
    private final AppProperties appProperties;

    public InfoController(ApplicationContext applicationContext,
                          Environment environment,
                          AppProperties appProperties) {
        this.applicationContext = applicationContext;
        this.environment = environment;
        this.appProperties = appProperties;
    }

    @GetMapping("/beans")
    public Map<String, Object> listBeans() {
        List<String> customBeans = new ArrayList<>();
        String[] all = applicationContext.getBeanDefinitionNames();
        Arrays.sort(all);
        for (String name : all) {
            try {
                Object bean = applicationContext.getBean(name);
                if (bean.getClass().getName().startsWith("com.internship.spring")) {
                    customBeans.add(name + "  [" + bean.getClass().getSimpleName() + "]");
                }
            } catch (Exception ignored) {}
        }
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("totalRegisteredBeans", applicationContext.getBeanDefinitionCount());
        result.put("customBeanCount", customBeans.size());
        result.put("customBeans", customBeans);
        return result;
    }

    @GetMapping("/properties")
    public Map<String, Object> properties() {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("appName", appProperties.getName());
        result.put("appVersion", appProperties.getVersion());
        result.put("appDescription", appProperties.getDescription());
        result.put("appFeatures", appProperties.getFeatures());
        result.put("greetingPrefix", appProperties.getGreeting().getPrefix());
        result.put("greetingMessage", appProperties.getGreeting().getMessage());
        result.put("spelItems", appProperties.getSpel().getItems());
        result.put("source", "All values bound via @ConfigurationProperties(prefix=\"app\")");
        return result;
    }

    @GetMapping("/profile")
    public Map<String, Object> activeProfile() {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("activeProfiles", Arrays.asList(environment.getActiveProfiles()));
        result.put("defaultProfiles", Arrays.asList(environment.getDefaultProfiles()));
        result.put("profileName", appProperties.getProfile().getName());
        result.put("database", appProperties.getProfile().getDatabase());
        result.put("h2ConsoleEnabled", environment.getProperty("spring.h2.console.enabled", "false"));
        result.put("h2ConsoleUrl", "http://localhost:8080/h2-console (only in local profile)");
        result.put("note", "Switch profiles with: -Dspring.profiles.active=dev or set SPRING_PROFILES_ACTIVE env var");
        return result;
    }

    @GetMapping("/environment")
    public Map<String, String> environmentInfo() {
        Map<String, String> result = new LinkedHashMap<>();
        String[] keys = {
            "spring.application.name", "spring.profiles.active",
            "spring.datasource.url", "spring.jpa.hibernate.ddl-auto",
            "server.port", "management.endpoints.web.exposure.include"
        };
        for (String key : keys) {
            String value = environment.getProperty(key, "(not set)");
            // Mask passwords
            if (key.contains("password")) value = "****";
            result.put(key, value);
        }
        return result;
    }
}
