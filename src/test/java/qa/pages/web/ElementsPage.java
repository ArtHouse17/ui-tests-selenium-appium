package qa.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public final class ElementsPage extends WebPage {
    private static final By ADD = By.cssSelector("button[onclick='addElement()']");
    private static final By DELETE = By.cssSelector("#elements button.added-manually");

    ElementsPage(WebDriver driver) {
        super(driver);
    }

    public void add() {
        click(ADD);
    }

    public void deleteOne() {
        click(DELETE);
    }

    public int count() {
        visible(ADD);
        return driver.findElements(DELETE).size();
    }
}
