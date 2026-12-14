package qa.drivers;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import qa.config.Config;

import java.net.MalformedURLException;
import java.net.URI;
import java.time.Duration;

public final class AndroidFactory {
    private AndroidFactory() {
    }

    public static AndroidDriver create() throws MalformedURLException {
        String packageName = Config.get("android.appPackage");
        String udid = Config.get("android.udid");
        if (udid.isBlank()) {
            throw new IllegalArgumentException("Укажите android.udid тестового устройства из adb devices");
        }

        // Отдельный тестовый эмулятор. Appium очищает данные Wikipedia перед каждым тестом.
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName(Config.get("android.deviceName"))
                .setUdid(udid)
                .setAppPackage(packageName)
                .setAppActivity(Config.get("android.appActivity"))
                .setAppWaitActivity(packageName + ".main.MainActivity,"
                        + packageName + ".onboarding.InitialOnboardingActivity")
                .setAppWaitDuration(Duration.ofSeconds(45))
                .setUiautomator2ServerLaunchTimeout(Duration.ofSeconds(60))
                .setNoReset(false)
                .setFullReset(false)
                .setAutoGrantPermissions(true);

        return new AndroidDriver(URI.create(Config.get("appium.url")).toURL(), options);
    }
}
