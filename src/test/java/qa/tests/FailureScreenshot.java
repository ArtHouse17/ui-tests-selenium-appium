package qa.tests;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestResult;
import org.testng.Reporter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class FailureScreenshot {
    private FailureScreenshot() {
    }

    public static void capture(TakesScreenshot driver, ITestResult result) {
        if (result.getStatus() != ITestResult.FAILURE) {
            return;
        }

        try {
            Path directory = Files.createDirectories(Path.of("target", "screenshots"));
            Path png = directory.resolve(result.getMethod().getMethodName() + "-" + result.getStartMillis() + ".png");
            Files.write(png, driver.getScreenshotAs(OutputType.BYTES));
            Reporter.log("Снимок при ошибке сохранён в " + png, true);
        } catch (IOException | RuntimeException e) {
            // Ошибка снимка не должна скрывать причину падения теста.
            Reporter.log("Не удалось сохранить снимок. " + e.getMessage(), true);
        }
    }
}
