package listeners;

import base.BaseTest;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utilities.ExtentManager;
import utilities.ScreenshotUtils;

public class TestListener implements ITestListener {

    private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = ExtentManager.getReportInstance()
                .createTest(result.getMethod().getMethodName());

        extentTest.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        extentTest.get().log(Status.PASS, "Test passed successfully");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        try {
            BaseTest baseTest = (BaseTest) result.getInstance();

            String screenshotPath = ScreenshotUtils.takeScreenshot(
                    baseTest.driver,
                    result.getMethod().getMethodName()
            );

            extentTest.get().log(Status.FAIL, result.getThrowable());
            extentTest.get().addScreenCaptureFromPath("../" + screenshotPath);

        } catch (Exception e) {
            extentTest.get().log(Status.FAIL, "Failed to attach screenshot: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        extentTest.get().log(Status.SKIP, "Test skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.getReportInstance().flush();
    }
}