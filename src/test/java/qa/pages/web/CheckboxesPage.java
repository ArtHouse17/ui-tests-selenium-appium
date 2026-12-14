package qa.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.net.URI;

public final class CheckboxesPage extends WebPage {
    private static final By TITLE = By.cssSelector("#content h3");
    private static final By FIRST = By.cssSelector("#checkboxes input:first-of-type");
    private static final By SECOND = By.cssSelector("#checkboxes input:nth-of-type(2)");
    private static final By HOME = By.cssSelector("a.home-link");

    CheckboxesPage(WebDriver driver) {
        super(driver);
    }

    public String title() {
        return visible(TITLE).getText();
    }

    public String path() {
        return URI.create(driver.getCurrentUrl()).getPath();
    }

    public boolean firstChecked() {
        return visible(FIRST).isSelected();
    }

    public boolean secondChecked() {
        return visible(SECOND).isSelected();
    }

    public void toggleFirst() {
        click(FIRST);
    }

    public void toggleSecond() {
        click(SECOND);
    }

    public HomePage returnHome() {
        click(HOME);
        return new HomePage(driver);
    }
}
