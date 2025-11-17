package TestComponent;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import resources.extentReports;
import java.util.*;

import java.io.IOException;

public class Listeners extends BaseTest implements ITestListener
{
    ExtentTest test;
    ExtentReports extent = extentReports.getReportObject();
    private static final ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();//thread safe

    @Override
    public void onTestStart(ITestResult result)
    {
        test = extent.createTest(result.getMethod().getMethodName());
        extentTest.set(test); //unique thread id -> (error validation test) -> test
    }

    @Override
    public void onTestSuccess(ITestResult result)
    {

        extentTest.get().log(Status.PASS, "Test Pass");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        extentTest.get().fail(result.getThrowable());
        WebDriver driver =null;
        try
        {
         driver = BaseTest.getDriver();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        String filepath = null;

        try {
            filepath= getScreenshot(result.getMethod().getMethodName(), driver);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        extentTest.get().addScreenCaptureFromPath(filepath, result.getMethod().getMethodName());
        //ss and attach to report
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}
