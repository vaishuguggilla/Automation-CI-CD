package vaishu.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {
	

	public static ExtentReports getReportObject()
	{
		
	String path = System.getProperty("user.dir") + "/reports/index.html";
    ExtentSparkReporter reporter = new ExtentSparkReporter(path);
    reporter.config().setReportName("Web Automation results");
    reporter.config().setDocumentTitle("Test Results");

    ExtentReports extent = new ExtentReports();                 // no type in front: assigns the field
    extent.attachReporter(reporter);
    extent.setSystemInfo("Tester", "Vaishu");
    return extent;
}
}

