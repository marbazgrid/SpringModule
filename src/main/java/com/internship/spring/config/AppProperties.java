package com.internship.spring.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.ArrayList;
import java.util.List;

/**
 * @ConfigurationProperties binds all properties prefixed with "app" into this class.
 * This is cleaner than scattered @Value annotations: refactoring a property name
 * only requires updating application.properties and this class — no ripple effect.
 */
@ConfigurationProperties(prefix = "app")
public class AppProperties {

    private String name;
    private String version;
    private String description;
    private List<String> features = new ArrayList<>();

    private Greeting greeting = new Greeting();
    private Profile profile = new Profile();
    private Spel spel = new Spel();

    // --- Nested: app.greeting.* ---

    public static class Greeting {
        private String message;
        private String prefix;

        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
        public String getPrefix() { return prefix; }
        public void setPrefix(String prefix) { this.prefix = prefix; }
    }

    // --- Nested: app.profile.* (set per-profile in application-{profile}.properties) ---

    public static class Profile {
        private String name;
        private String database;

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getDatabase() { return database; }
        public void setDatabase(String database) { this.database = database; }
    }

    // --- Nested: app.spel.* ---

    public static class Spel {
        private String items;

        public String getItems() { return items; }
        public void setItems(String items) { this.items = items; }
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<String> getFeatures() { return features; }
    public void setFeatures(List<String> features) { this.features = features; }

    public Greeting getGreeting() { return greeting; }
    public void setGreeting(Greeting greeting) { this.greeting = greeting; }

    public Profile getProfile() { return profile; }
    public void setProfile(Profile profile) { this.profile = profile; }

    public Spel getSpel() { return spel; }
    public void setSpel(Spel spel) { this.spel = spel; }
}
