package stepdefinitions;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;

import base.DriverSetup;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.ExtendManager;
import utils.ScreenshotUtil;

public class Hooks {
    WebDriver driver;

    static ExtentReports extent = ExtendManager.getInstance();
    static ExtentTest test;

    @Before
    public void setup(Scenario scenario) {

        String browser = System.getProperty("browser", "chrome");
        String headless = System.getProperty("headless", "false");

        DriverSetup.initDriver(browser, Boolean.parseBoolean(headless));

        driver = DriverSetup.getDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/");

        // 🔥 Create test entry in report
        test = extent.createTest(scenario.getName());
    }

    @After
    public void tearDown(Scenario scenario) throws IOException {

        if (scenario.isFailed()) {

            String path = ScreenshotUtil.captureScreenshot(driver, scenario.getName());
            try {
                test.fail("Test Failed",
                        MediaEntityBuilder.createScreenCaptureFromPath(path).build());
            } catch (Exception e) {
                test.fail("Screenshot attach failed");
            }

        } else {
            test.pass("Test Passed");
        }

        DriverSetup.quitDriver();
        extent.flush();   // VERY IMPORTANT
    }
}
