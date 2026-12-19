package utilities;

import java.io.File;
import java.io.IOException;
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
    ExtentTest test;

    public void onStart(ITestContext context) {
        extent = ExtentReportManager.createReport();
    }

    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getMethod().getMethodName());
    }

    public void onTestSuccess(ITestResult result) {
        test.log(Status.PASS, "Test Passed");
    }

    public void onTestFailure(ITestResult result) {
        test.log(Status.FAIL, "Test Failed");
        test.log(Status.FAIL, result.getThrowable());

        try {
            WebDriver driver = ((BaseTest) result.getInstance()).driver;
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String path = "./screenshots/" + result.getMethod().getMethodName() + ".png";
            Files.createDirectories(Paths.get("./screenshots"));
            Files.copy(src.toPath(), Paths.get(path), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            test.addScreenCaptureFromPath("../screenshots/" + result.getMethod().getMethodName() + ".png");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void onTestSkipped(ITestResult result) {
        test.log(Status.SKIP, "Test Skipped");
    }

    public void onFinish(ITestContext context) {
        extent.flush();
    }
}