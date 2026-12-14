package qa.pages.web;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public final class AlertsPage extends WebPage {
    private static final By PROMPT = By.cssSelector("button[onclick='jsPrompt()']");
    private static final By CONFIRM = By.cssSelector("button[onclick='jsConfirm()']");
    private static final By RESULT = By.id("result");

    AlertsPage(WebDriver driver) {
        super(driver);
    }

    public void enterPrompt(String text) {
        click(PROMPT);
        Alert prompt = wait.until(ExpectedConditions.alertIsPresent());
        prompt.sendKeys(text);
        prompt.accept();
    }

    public void cancelConfirmation() {
        click(CONFIRM);
        wait.until(ExpectedConditions.alertIsPresent()).dismiss();
    }

    public String result() {
        return visible(RESULT).getText();
    }
}
