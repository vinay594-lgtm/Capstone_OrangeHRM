package utils;


import java.io.File;
import java.nio.file.Files;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;





public class ScreenshotUtil {

	public static void capture(WebDriver driver, String name) {
		try {
			File src =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			Files.copy(src.toPath(), new File("screenshots/" + name + ".png").toPath());
		} catch(Exception e) {}
	}
}
