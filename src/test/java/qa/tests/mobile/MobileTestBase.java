package qa.tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import qa.drivers.AndroidFactory;
import qa.pages.mobile.ExploreScreen;
import qa.tests.FailureScreenshot;

import java.net.MalformedURLException;

abstract class MobileTestBase {
    private AndroidDriver driver;
    protected ExploreScreen explore;

    @BeforeMethod
    public void launchWikipedia() throws MalformedURLException {
        driver = AndroidFactory.create();
        explore = new ExploreScreen(driver).awaitHome();
    }

    @AfterMethod(alwaysRun = true)
    public void closeWikipedia(ITestResult result) {
        if (driver == null) {
            return;
        }
        try {
            FailureScreenshot.capture(driver, result);
        } finally {
            driver.quit();
            driver = null;
        }
    }
}
