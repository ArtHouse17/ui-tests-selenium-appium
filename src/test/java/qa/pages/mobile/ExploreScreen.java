package qa.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public final class ExploreScreen extends WikiScreen {
    private static final By SKIP = id("fragment_onboarding_skip_button");
    private static final By SEARCH_BAR = id("search_container");
    private static final By EXPLORE_TAB = id("nav_tab_explore");
    private static final By SEARCH_TAB = id("nav_tab_search");
    private static final By EMPTY_HISTORY = id("history_empty_title");

    public ExploreScreen(AndroidDriver driver) {
        super(driver);
    }

    public ExploreScreen awaitHome() {
        wait.until(ExpectedConditions.or(
                ExpectedConditions.elementToBeClickable(SKIP),
                ExpectedConditions.visibilityOfElementLocated(EXPLORE_TAB)));
        if (!driver.findElements(SKIP).isEmpty()) {
            tap(SKIP);
        }
        visible(EXPLORE_TAB);
        return this;
    }

    public boolean searchAvailable() {
        return visible(SEARCH_BAR).isEnabled();
    }

    public boolean searchTabAvailable() {
        return visible(SEARCH_TAB).isEnabled();
    }

    public String openEmptyHistory() {
        tap(SEARCH_TAB);
        return visible(EMPTY_HISTORY).getText();
    }

    public SearchScreen openSearch() {
        tap(SEARCH_BAR);
        return new SearchScreen(driver);
    }
}
