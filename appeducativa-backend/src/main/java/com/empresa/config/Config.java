package com.empresa.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Config {
    private static final Properties props = new Properties();

    static {
        try (InputStream input = Config.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException("No se encontró config.properties");
            }
            props.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Error cargando la configuración", e);
        }
    }

    // lee: System property -> ENV_VAR (BCRYPT_ROUNDS) -> properties file
    public static String get(String key) {
        // 1. System property (java -Dkey=value)
        String sys = System.getProperty(key);
        if (sys != null && !sys.isBlank()) return sys;

        // 2. ENV variable, convertimos foo.bar -> FOO_BAR
        String envKey = key.toUpperCase().replace('.', '_');
        String env = System.getenv(envKey);
        if (env != null && !env.isBlank()) return env;

        // 3. properties file
        return props.getProperty(key);
    }

    public static String get(String key, String defaultValue) {
        String v = get(key);
        return v != null ? v : defaultValue;
    }

    public static int getInt(String key, int defaultValue) {
        String v = get(key);
        if (v == null) return defaultValue;
        try {
            return Integer.parseInt(v.trim());
        } catch (NumberFormatException ex) {
            return defaultValue;
        }
    }

    public static long getLong(String key, long defaultValue) {
        String v = get(key);
        if (v == null) return defaultValue;
        try {
            return Long.parseLong(v.trim());
        } catch (NumberFormatException ex) {
            return defaultValue;
        }
    }

    public static boolean getBoolean(String key, boolean defaultValue) {
        String v = get(key);
        if (v == null) return defaultValue;
        return Boolean.parseBoolean(v.trim());
    }
}