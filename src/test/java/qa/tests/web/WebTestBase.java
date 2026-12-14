package qa.tests.web;

import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import qa.drivers.BrowserFactory;
import qa.pages.web.HomePage;
import qa.tests.FailureScreenshot;

abstract class WebTestBase {
    private WebDriver driver;
    protected HomePage home;

    @BeforeMethod
    public void launchBrowser() {
        driver = BrowserFactory.create();
        home = new HomePage(driver).open();
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser(ITestResult result) {
        if (driver == null) {
            return;
        }
        try {
            FailureScreenshot.capture((TakesScreenshot) driver, result);
        } finally {
            driver.quit();
            driver = null;
        }
    }
}
