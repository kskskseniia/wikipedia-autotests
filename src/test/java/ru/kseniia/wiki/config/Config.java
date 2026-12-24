package ru.kseniia.wiki.config;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.time.Duration;
import java.util.Properties;

public final class Config {

    private static final Properties DEFAULTS = load();

    private Config() {
    }

    private static Properties load() {
        Properties properties = new Properties();

        try (InputStream input = Config.class
                .getResourceAsStream("/config.properties")) {

            if (input == null) {
                throw new IllegalStateException(
                        "Не найден файл config.properties"
                );
            }

            properties.load(input);
            return properties;

        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public static String get(String key) {
        String value = System.getProperty(
                key, DEFAULTS.getProperty(key)
        );

        if (value == null) {
            throw new IllegalArgumentException(
                    "Не задан параметр: " + key
            );
        }

        return value.trim();
    }

    public static Duration timeout(String key) {
        long seconds = Long.parseLong(get(key));

        if (seconds <= 0) {
            throw new IllegalArgumentException(
                    "Тайм-аут должен быть больше нуля"
            );
        }

        return Duration.ofSeconds(seconds);
    }
}