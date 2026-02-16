package utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BaseUtils {
	
	private static final int DEFAULT_TIMEOUT =10;
	
	
	public static void waitTillVisible(WebDriver driver, By locator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	public static void waitTillClickable(WebDriver driver, By locator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
		wait.until(ExpectedConditions.elementToBeClickable(locator));
	} 
	
	public static void getScreenshot(WebDriver driver, String testname) throws IOException {
		String projectPath = System.getProperty("user.dir");
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		Path screenshotDir = Path.of(projectPath, "screenshots");

            // Create screenshots directory if not exists
            if (!Files.exists(screenshotDir)) {
                Files.createDirectories(screenshotDir);
            }

            Path dest = screenshotDir.resolve(testname + ".png");

            Files.copy(src.toPath(), dest, StandardCopyOption.REPLACE_EXISTING);

	}

}
