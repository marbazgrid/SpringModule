package com.internship.spring.lifecycle;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * @Lazy prevents this bean from being initialized at startup.
 * It is only created the first time it is accessed through a proxy.
 * Useful for heavy beans (caches, external connections) to reduce startup time.
 */
@Component
@Lazy
public class HeavyLazyBean {

    private static final Logger log = LoggerFactory.getLogger(HeavyLazyBean.class);

    private boolean initialized = false;
    private LocalDateTime initTime;

    @PostConstruct
    public void init() {
        log.info("HeavyLazyBean: @PostConstruct — initialized on first access, NOT at startup");
        this.initialized = true;
        this.initTime = LocalDateTime.now();
    }

    public boolean isInitialized() { return initialized; }
    public LocalDateTime getInitTime() { return initTime; }

    public String getStatus() {
        return initialized ? "LAZY BEAN INITIALIZED at " + initTime : "NOT YET INITIALIZED";
    }
}
