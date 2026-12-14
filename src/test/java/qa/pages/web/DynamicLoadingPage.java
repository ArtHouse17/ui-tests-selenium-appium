package qa.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public final class DynamicLoadingPage extends WebPage {
    private static final By RENDERED_EXAMPLE = By.cssSelector("a[href='/dynamic_loading/2']");
    private static final By START = By.cssSelector("#start button");
    private static final By LOADING = By.id("loading");
    private static final By FINISH = By.cssSelector("#finish h4");

    DynamicLoadingPage(WebDriver driver) {
        super(driver);
    }

    public void startRendering() {
        click(RENDERED_EXAMPLE);
        click(START);
    }

    public String loadedText() {
        String text = visible(FINISH).getText();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(LOADING));
        return text;
    }
}
