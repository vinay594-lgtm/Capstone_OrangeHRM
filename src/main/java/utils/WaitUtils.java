package utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {

	public static void waitForVisible(WebDriver driver, By locator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	public static void waitForPresence(WebDriver driver, By locator) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
	    wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}

	public static void waitForAnyText(WebDriver driver, String text, int timeout) {
	    new WebDriverWait(driver, Duration.ofSeconds(timeout)).until(d -> 
	        d.getPageSource().contains(text));
	}
	public static void waitForLoaderToDisappear(WebDriver driver) {
	    By loader = By.cssSelector(".oxd-form-loader");
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
	    wait.until(ExpectedConditions.invisibilityOfElementLocated(loader));
	}

	public static void waitForClickable(WebDriver driver, By locator) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
	    wait.until(ExpectedConditions.elementToBeClickable(locator));
	}
}
