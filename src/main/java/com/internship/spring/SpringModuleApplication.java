package com.internship.spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

import com.internship.spring.config.AppProperties;

@SpringBootApplication
@EnableConfigurationProperties(AppProperties.class)
public class SpringModuleApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringModuleApplication.class, args);
    }
}
