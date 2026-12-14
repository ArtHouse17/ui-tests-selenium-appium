package qa.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import qa.config.Config;

import java.util.List;

public final class HomePage extends WebPage {
    private static final By HEADING = By.cssSelector("#content h1.heading");
    private static final By FILTER = By.id("example-filter");
    private static final By MATCHES = By.cssSelector("#content li:not([hidden]) > a");
    private static final By NO_MATCHES = By.id("example-filter-empty");
    private static final By CHECKBOXES = By.linkText("Checkboxes");
    private static final By DROPDOWN = By.linkText("Dropdown");
    private static final By ALERTS = By.linkText("JavaScript Alerts");
    private static final By LOADING = By.linkText("Dynamic Loading");
    private static final By ELEMENTS = By.linkText("Add/Remove Elements");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        driver.get(Config.get("web.url"));
        visible(HEADING);
        return this;
    }

    public String heading() {
        return visible(HEADING).getText();
    }

    public void filterBy(String query) {
        visible(FILTER).sendKeys(query);
    }

    public void clearFilter() {
        visible(FILTER).sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(NO_MATCHES));
    }

    public int matchCount() {
        return driver.findElements(MATCHES).size();
    }

    public List<String> matchingNames() {
        return driver.findElements(MATCHES).stream().map(WebElement::getText).toList();
    }

    public String emptyMessage() {
        return visible(NO_MATCHES).getText();
    }

    public CheckboxesPage openCheckboxes() {
        click(CHECKBOXES);
        return new CheckboxesPage(driver);
    }

    public DropdownPage openDropdown() {
        click(DROPDOWN);
        return new DropdownPage(driver);
    }

    public AlertsPage openAlerts() {
        click(ALERTS);
        return new AlertsPage(driver);
    }

    public DynamicLoadingPage openDynamicLoading() {
        click(LOADING);
        return new DynamicLoadingPage(driver);
    }

    public ElementsPage openElements() {
        click(ELEMENTS);
        return new ElementsPage(driver);
    }
}
