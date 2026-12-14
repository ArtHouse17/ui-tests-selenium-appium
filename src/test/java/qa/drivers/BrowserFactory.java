package qa.drivers;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chromium.ChromiumOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import qa.config.Config;

import java.util.Locale;

public final class BrowserFactory {
    private BrowserFactory() {
    }

    public static WebDriver create() {
        return switch (Config.get("web.browser").toLowerCase(Locale.ROOT)) {
            case "chrome" -> new ChromeDriver(configure(new ChromeOptions()));
            case "edge" -> new EdgeDriver(configure(new EdgeOptions()));
            default -> throw new IllegalArgumentException("web.browser должен быть chrome или edge");
        };
    }

    private static <T extends ChromiumOptions<T>> T configure(T options) {
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        options.addArguments("--window-size=1440,1000");
        if (Config.flag("web.headless")) {
            options.addArguments("--headless");
        }
        return options;
    }
}
