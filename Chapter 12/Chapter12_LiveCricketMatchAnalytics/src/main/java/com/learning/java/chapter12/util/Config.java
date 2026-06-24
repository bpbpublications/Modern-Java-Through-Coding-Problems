package com.learning.java.chapter12.util;

import java.io.InputStream;
import java.util.Properties;

public class Config {
    private final Properties p = new Properties();

    public Config() {
        try (InputStream in = getClass().getResourceAsStream("/application.properties")) {
            if (in != null) p.load(in);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load application.properties", e);
        }
    }

    public String get(String key, String defaultValue) {
        String env = System.getenv(key.toUpperCase().replace('.', '_'));
        if (env != null && !env.isBlank()) return env;
        return p.getProperty(key, defaultValue);
    }
}
