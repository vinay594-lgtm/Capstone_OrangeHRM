package utils;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtil {
	public static String captureScreenshot(WebDriver driver, String name) throws IOException {

	    String path = "target/screenshots/" + name + ".png";

	    File src = ((TakesScreenshot) driver)
	            .getScreenshotAs(OutputType.FILE);

	    File dest = new File(path);

	    FileUtils.copyFile(src, dest);

	    return path;
	}
}
