package com.internship.spring.service;

import com.internship.spring.config.AppProperties;
import org.springframework.stereotype.Service;

@Service
public class GreetingService {

    private final AppProperties appProperties;

    public GreetingService(AppProperties appProperties) {
        this.appProperties = appProperties;
    }

    public String greet(String name) {
        String prefix = appProperties.getGreeting().getPrefix();
        String message = appProperties.getGreeting().getMessage();
        return prefix + " " + name + "! " + message;
    }

    public String getAppInfo() {
        return appProperties.getName() + " v" + appProperties.getVersion()
                + " — " + appProperties.getDescription();
    }
}
