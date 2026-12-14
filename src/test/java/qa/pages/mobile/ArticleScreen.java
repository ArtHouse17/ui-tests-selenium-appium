package qa.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public final class ArticleScreen extends WikiScreen {
    private static final By TOOLBAR_SEARCH = id("page_toolbar_button_search");
    private static final By ERROR = id("page_error");
    // Заголовок статьи публикуется WebView в дереве доступности. При сетевой
    // ошибке то же название бывает в панели приложения, поэтому ищем внутри WebView.
    private static final By HEADING = By.xpath(
            "(//android.webkit.WebView//*[@heading='true']/descendant-or-self::*"
                    + "[@text != '' or @content-desc != ''])[1]");
    private static final By DOCUMENT = By.xpath(
            "//android.webkit.WebView[@text != '' or @content-desc != '']");

    ArticleScreen(AndroidDriver driver) {
        super(driver);
    }

    public String title() {
        visible(TOOLBAR_SEARCH);
        return wait.withMessage("WebView не показал заголовок статьи").until(d -> {
            if (d.findElements(ERROR).stream().anyMatch(WebElement::isDisplayed)) {
                throw new AssertionError("Wikipedia показала ошибку загрузки статьи");
            }
            // Некоторые версии WebView отдают название документа на корневом узле.
            String heading = accessibleText(HEADING);
            return heading != null ? heading : accessibleText(DOCUMENT);
        });
    }

    private String accessibleText(By locator) {
        for (WebElement node : driver.findElements(locator)) {
            if (node.isDisplayed()) {
                String text = node.getText();
                if (!text.isBlank()) {
                    return text.trim();
                }
                String description = node.getAttribute("content-desc");
                if (description != null && !description.isBlank()) {
                    return description.trim();
                }
            }
        }
        return null;
    }
}
