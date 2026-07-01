package utilities;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtility {

	WebDriver driver;

	public WaitUtility(WebDriver driver) {

		this.driver = driver;
	}

	public void waitForElement(WebElement citizenLoginButton) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.visibilityOf((WebElement) citizenLoginButton));
	}

	public void scrollTillEndOfPage() throws InterruptedException {

		JavascriptExecutor js = (JavascriptExecutor) driver;

		long lastHeight = (Long) js.executeScript("return document.body.scrollHeight");

		while (true) {

			js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

			Thread.sleep(2000);

			long newHeight = (Long) js.executeScript("return document.body.scrollHeight");

			if (newHeight == lastHeight) {
				break;
			}

			lastHeight = newHeight;
		}
	}

	public void scrollSlowlyTillEndOfPage() throws InterruptedException {

		JavascriptExecutor js = (JavascriptExecutor) driver;

		long pageHeight = (Long) js.executeScript("return document.body.scrollHeight");

		for (int i = 0; i < pageHeight; i += 300) {

			js.executeScript("window.scrollTo(0, arguments[0]);", i);

			Thread.sleep(1000);
		}
	}
}
