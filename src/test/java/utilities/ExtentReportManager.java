package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {
    public static ExtentReports createReport() {
        ExtentSparkReporter spark = new ExtentSparkReporter("./reports/ExtentReport.html");
        spark.config().setReportName("Automation Exercise Report");
        spark.config().setDocumentTitle("Test Report");
        
        ExtentReports extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Browser", "Chrome");
        extent.setSystemInfo("Tester", "SDET");
        return extent;
    }
}