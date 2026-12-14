package qa.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public final class DropdownPage extends WebPage {
    private static final By DROPDOWN = By.id("dropdown");

    DropdownPage(WebDriver driver) {
        super(driver);
    }

    public void select(String label) {
        new Select(visible(DROPDOWN)).selectByVisibleText(label);
    }

    public String selectedValue() {
        return visible(DROPDOWN).getDomProperty("value");
    }
}
