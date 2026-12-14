package qa.config;

import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Locale;
import java.util.Properties;

public final class Config {
    private static final Properties DEFAULTS = load();

    private Config() {
    }

    private static Properties load() {
        Properties properties = new Properties();
        try (var stream = Config.class.getResourceAsStream("/config.properties")) {
            if (stream == null) {
                throw new IllegalStateException("Не найден config.properties");
            }
            properties.load(new InputStreamReader(stream, StandardCharsets.UTF_8));
            return properties;
        } catch (IOException e) {
            throw new IllegalStateException("Ошибка чтения config.properties", e);
        }
    }

    public static String get(String key) {
        String value = System.getProperty(key, DEFAULTS.getProperty(key));
        if (value == null) {
            throw new IllegalArgumentException("Нет настройки " + key);
        }
        return value.trim();
    }

    public static boolean flag(String key) {
        return switch (get(key).toLowerCase(Locale.ROOT)) {
            case "true" -> true;
            case "false" -> false;
            default -> throw new IllegalArgumentException(key + " должен быть true или false");
        };
    }

    public static Duration timeout(String key) {
        long seconds = Long.parseLong(get(key));
        if (seconds < 1) {
            throw new IllegalArgumentException(key + " должен быть больше нуля");
        }
        return Duration.ofSeconds(seconds);
    }
}
