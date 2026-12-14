package qa.pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import qa.config.Config;

abstract class WikiScreen {
    protected final AndroidDriver driver;
    protected final WebDriverWait wait;

    WikiScreen(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Config.timeout("android.timeout"));
        wait.ignoring(StaleElementReferenceException.class);
    }

    protected static By id(String name) {
        return AppiumBy.id(Config.get("android.appPackage") + ":id/" + name);
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void tap(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }
}
