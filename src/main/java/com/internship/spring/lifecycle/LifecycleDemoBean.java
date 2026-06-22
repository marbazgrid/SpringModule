package com.internship.spring.lifecycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * Demonstrates Spring bean lifecycle:
 * 1. Constructor called (Spring creates the instance)
 * 2. Dependencies injected
 * 3. @PostConstruct — initialization logic runs
 * 4. Bean is in use
 * 5. @PreDestroy — cleanup logic runs before context closes
 */
@Component
public class LifecycleDemoBean {

    private static final Logger log = LoggerFactory.getLogger(LifecycleDemoBean.class);

    private String status = "CONSTRUCTED";
    private LocalDateTime initTime;
    private LocalDateTime destroyTime;

    public LifecycleDemoBean() {
        log.info("LifecycleDemoBean: constructor called");
    }

    @PostConstruct
    public void init() {
        this.status = "INITIALIZED";
        this.initTime = LocalDateTime.now();
        log.info("LifecycleDemoBean: @PostConstruct called — bean is ready at {}", initTime);
    }

    @PreDestroy
    public void cleanup() {
        this.status = "DESTROYED";
        this.destroyTime = LocalDateTime.now();
        log.info("LifecycleDemoBean: @PreDestroy called — bean is being destroyed at {}", destroyTime);
    }

    public String getStatus() { return status; }
    public LocalDateTime getInitTime() { return initTime; }
    public LocalDateTime getDestroyTime() { return destroyTime; }
}
