package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExcelUtils {

	public static ExtentReports getReport() {
		
		ExtentSparkReporter reporter = new ExtentSparkReporter("reports/ExtentReport.html");
		ExtentReports extent = new ExtentReports();
		extent.attachReporter(reporter);
		return extent;
	}
}
