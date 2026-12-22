package utilities;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import testCases.api.BaseTest;

public class TestListener implements ITestListener {

    ExtentReports extent;
    ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    private static final Logger logger = LogManager.getLogger(TestListener.class);

    public void onStart(ITestContext context) {
        extent = ExtentReportManager.createReport();
    }

    public void onTestStart(ITestResult result) {
        synchronized (extent) {
            test.set(extent.createTest(result.getMethod().getMethodName()));
        }
        logger.info("Test Started: " + result.getMethod().getMethodName());
    }

    public void onTestSuccess(ITestResult result) {
        test.get().log(Status.PASS, "Test Passed");
        logger.info("Test Passed: " + result.getMethod().getMethodName());
        test.remove();
    }

    public void onTestFailure(ITestResult result) {
        test.get().log(Status.FAIL, "Test Failed");
        test.get().log(Status.FAIL, result.getThrowable());
        logger.error("Test Failed: " + result.getMethod().getMethodName());

        // Screenshot sirf UI test ke liye, API test me driver hota hi nahi
        if (result.getInstance() instanceof BaseTest) {
            try {
                WebDriver driver = ((BaseTest) result.getInstance()).getDriver();
                if (driver != null) {
                    File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                    String path = "./screenshots/" + result.getMethod().getMethodName() + ".png";
                    Files.createDirectories(Paths.get("./screenshots"));
                    Files.copy(src.toPath(), Paths.get(path), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                    test.get().addScreenCaptureFromPath("../screenshots/" + result.getMethod().getMethodName() + ".png");
                }
            } catch (Exception e) {
                logger.warn("Screenshot nahi le paye: " + e.getMessage());
            }
        }
        test.remove();
    }

    public void onTestSkipped(ITestResult result) {
        if (test.get() != null) {
            test.get().log(Status.SKIP, "Test Skipped");
        }
        logger.warn("Test Skipped: " + result.getMethod().getMethodName());
        test.remove();
    }

    public void onFinish(ITestContext context) {
        extent.flush();
    }
}