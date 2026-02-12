package runners;


import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src/test/resources/features",
		glue = {"stepdefinitions"},
		plugin = {"pretty","html:target/cucumber-report/html"},
		monochrome = true
		)
public class TestRunner extends AbstractTestNGCucumberTests {
    @Parameters({"browser", "headless"})
    @BeforeTest
    public void setParameters(@Optional("edge") String browser, @Optional("false") String headless) {
        System.setProperty("browser", browser);
        System.setProperty("headless", headless);
    }

}
