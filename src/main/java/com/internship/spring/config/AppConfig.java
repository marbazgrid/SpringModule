package com.internship.spring.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

/**
 * General application configuration.
 *
 * @PropertySource loads custom.properties alongside application.properties.
 * SpEL (#{ }) is used to call .split('-') on a property value at injection time,
 * converting a dash-separated string into a String array.
 */
@Configuration
@PropertySource("classpath:custom.properties")
public class AppConfig {

    // @Value with SpEL: reads property, calls .split('-'), injects as array
    @Value("#{'${app.spel.items}'.split('-')}")
    private String[] spelItems;

    // Plain @Value from custom.properties loaded via @PropertySource
    @Value("${custom.welcome}")
    private String customWelcome;

    @Value("${custom.environment}")
    private String customEnvironment;

    // Factory bean: produces a shared DateTimeFormatter bean
    @Bean
    public DateTimeFormatter isoDateFormatter() {
        return DateTimeFormatter.ISO_LOCAL_DATE;
    }

    public String[] getSpelItems() { return spelItems; }
    public String getCustomWelcome() { return customWelcome; }
    public String getCustomEnvironment() { return customEnvironment; }

    public List<String> getSpelItemsAsList() {
        return Arrays.asList(spelItems);
    }
}
