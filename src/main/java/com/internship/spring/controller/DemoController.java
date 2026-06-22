package com.internship.spring.controller;

import com.internship.spring.config.AppConfig;
import com.internship.spring.lifecycle.HeavyLazyBean;
import com.internship.spring.lifecycle.LifecycleDemoBean;
import com.internship.spring.service.GreetingService;
import com.internship.spring.service.foo.Foo;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Demonstrates IoC/DI, Lifecycle, SpEL, and Lazy loading concepts.
 *
 * Endpoints:
 *   GET /api/demo/di          — shows @Primary and @Qualifier injection
 *   GET /api/demo/lifecycle   — shows @PostConstruct init time
 *   GET /api/demo/lazy        — triggers @Lazy bean initialization
 *   GET /api/demo/spel        — shows SpEL split array
 *   GET /api/demo/greeting    — shows @ConfigurationProperties-driven greeting
 */
@RestController
@RequestMapping("/api/demo")
public class DemoController {

    // Constructor injection — Spring selects @Primary bean automatically
    private final Foo primaryFoo;

    // @Qualifier selects the "alternative" bean explicitly
    private final Foo alternativeFoo;

    private final LifecycleDemoBean lifecycleBean;

    // @Lazy on the injection point: Spring injects a CGLIB proxy here.
    // The real HeavyLazyBean is initialized only on first method call.
    private final HeavyLazyBean heavyLazyBean;

    private final GreetingService greetingService;
    private final AppConfig appConfig;

    public DemoController(
            Foo primaryFoo,
            @Qualifier("alternative") Foo alternativeFoo,
            LifecycleDemoBean lifecycleBean,
            @Lazy HeavyLazyBean heavyLazyBean,
            GreetingService greetingService,
            AppConfig appConfig) {
        this.primaryFoo = primaryFoo;
        this.alternativeFoo = alternativeFoo;
        this.lifecycleBean = lifecycleBean;
        this.heavyLazyBean = heavyLazyBean;
        this.greetingService = greetingService;
        this.appConfig = appConfig;
    }

    @GetMapping("/di")
    public Map<String, String> dependencyInjectionDemo() {
        Map<String, String> result = new LinkedHashMap<>();
        result.put("concept", "IoC & Dependency Injection");
        result.put("primaryFoo_class", primaryFoo.getClass().getSimpleName());
        result.put("primaryFoo_result", primaryFoo.doSomething());
        result.put("primaryFoo_description", primaryFoo.getDescription());
        result.put("alternativeFoo_class", alternativeFoo.getClass().getSimpleName());
        result.put("alternativeFoo_result", alternativeFoo.doSomething());
        result.put("alternativeFoo_description", alternativeFoo.getDescription());
        result.put("injection_type", "Constructor injection with @Primary and @Qualifier");
        return result;
    }

    @GetMapping("/lifecycle")
    public Map<String, Object> lifecycleDemo() {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("concept", "Bean Lifecycle");
        result.put("bean", "LifecycleDemoBean");
        result.put("status", lifecycleBean.getStatus());
        result.put("initTime", lifecycleBean.getInitTime());
        result.put("note", "@PostConstruct ran at startup; @PreDestroy will run when context closes");
        return result;
    }

    @GetMapping("/lazy")
    public Map<String, Object> lazyBeanDemo() {
        // First call to any method triggers real bean initialization via CGLIB proxy
        String status = heavyLazyBean.getStatus();
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("concept", "Lazy Initialization");
        result.put("bean", "HeavyLazyBean");
        result.put("status", status);
        result.put("initialized", heavyLazyBean.isInitialized());
        result.put("initTime", heavyLazyBean.getInitTime());
        result.put("note", "This bean was NOT created at startup — only when this endpoint was called");
        return result;
    }

    @GetMapping("/spel")
    public Map<String, Object> spelDemo() {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("concept", "Spring Expression Language (SpEL)");
        result.put("rawProperty", "app.spel.items = spring-boot-ioc-di-configuration-testing");
        result.put("spelExpression", "#{'${app.spel.items}'.split('-')}");
        result.put("splitResult", appConfig.getSpelItemsAsList());
        result.put("arrayLength", appConfig.getSpelItems().length);
        result.put("customWelcome", appConfig.getCustomWelcome());
        result.put("customEnvironment", appConfig.getCustomEnvironment());
        return result;
    }

    @GetMapping("/greeting")
    public Map<String, String> greetingDemo(
            @RequestParam(defaultValue = "Mentor") String name) {
        Map<String, String> result = new LinkedHashMap<>();
        result.put("concept", "@ConfigurationProperties driven greeting");
        result.put("greeting", greetingService.greet(name));
        result.put("appInfo", greetingService.getAppInfo());
        return result;
    }
}
