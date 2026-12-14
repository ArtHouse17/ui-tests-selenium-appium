package qa.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public final class SearchScreen extends WikiScreen {
    private static final By INPUT = id("search_src_text");
    private static final By CLEAR = id("search_close_btn");
    private static final By TITLE = id("page_list_item_title");
    private static final By EMPTY_MESSAGE = id("search_empty_message");

    SearchScreen(AndroidDriver driver) {
        super(driver);
    }

    public SearchScreen searchFor(String query) {
        visible(INPUT).sendKeys(query);
        return this;
    }

    public String query() {
        return visible(INPUT).getText();
    }

    public List<String> resultTitles() {
        visible(TITLE);
        return wait.until(d -> {
            List<String> titles = d.findElements(TITLE).stream()
                    .filter(WebElement::isDisplayed)
                    .map(WebElement::getText)
                    .filter(title -> !title.isBlank())
                    .toList();
            return titles.isEmpty() ? null : titles;
        });
    }

    public ArticleScreen openResult(String title) {
        // В выдаче могут быть статьи с похожими названиями. Выбираем точное совпадение.
        wait.withMessage("Не найдена статья «" + title + "»").until(d -> {
            for (WebElement result : d.findElements(TITLE)) {
                if (result.isDisplayed() && title.equals(result.getText())) {
                    result.click();
                    return true;
                }
            }
            return false;
        });
        return new ArticleScreen(driver);
    }

    public void clear() {
        tap(CLEAR);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(CLEAR));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(TITLE));
    }

    public String emptyMessage() {
        return visible(EMPTY_MESSAGE).getText();
    }

    public boolean hasResults() {
        return driver.findElements(TITLE).stream().anyMatch(WebElement::isDisplayed);
    }
}
