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
        spark.config().setOfflineMode(true);
        extent.setSystemInfo("Browser", ReadConfig.getProperty("browser"));
        extent.setSystemInfo("Headless", System.getProperty("headless",
                String.valueOf(ReadConfig.getProperty("headless"))));
        extent.setSystemInfo("OS", System.getProperty("os.name"));
        extent.setSystemInfo("Java Version", System.getProperty("java.version"));
        extent.setSystemInfo("Tester", "SDET");
        return extent;
    }
}