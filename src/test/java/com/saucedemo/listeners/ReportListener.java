package com.saucedemo.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.saucedemo.base.BaseTest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ReportListener implements ITestListener {

    private static final Logger log = LogManager.getLogger(ReportListener.class);
    private static final String REPORT_PATH = "reports/ExtentReport.html";
    private static final String EXTENT_TEST = "extentTest";

    private ExtentReports extent;

    @Override
    public void onStart(ITestContext context) {
        log.info("Menyiapkan report di {}", REPORT_PATH);
        ExtentSparkReporter spark = new ExtentSparkReporter(REPORT_PATH);
        spark.config().setDocumentTitle("SauceDemo Test Report");
        spark.config().setReportName(context.getSuite().getName());

        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Website", BaseTest.BASE_URL);
        extent.setSystemInfo("Browser", "Chrome");
        extent.setSystemInfo("OS", System.getProperty("os.name"));
        extent.setSystemInfo("Java", System.getProperty("java.version"));
    }

    @Override
    public void onTestStart(ITestResult result) {
        getExtentTest(result);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        getExtentTest(result).pass("Test berhasil");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = getExtentTest(result);
        test.fail(result.getThrowable());

        String screenshot = takeScreenshot(result);
        if (screenshot != null) {
            test.fail("Screenshot saat gagal",
                    MediaEntityBuilder.createScreenCaptureFromBase64String(screenshot).build());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = getExtentTest(result);
        if (result.getThrowable() != null) {
            test.skip(result.getThrowable());
        } else {
            test.skip("Test dilewati");
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
        log.info("Report tersimpan di {}", REPORT_PATH);
    }

    private ExtentTest getExtentTest(ITestResult result) {
        ExtentTest test = (ExtentTest) result.getAttribute(EXTENT_TEST);
        if (test == null) {
            test = extent.createTest(TestListener.getTestName(result), result.getMethod().getDescription());
            result.setAttribute(EXTENT_TEST, test);
        }
        return test;
    }

    private String takeScreenshot(ITestResult result) {
        WebDriver driver = ((BaseTest) result.getInstance()).getDriver();
        if (driver == null) {
            return null;
        }
        try {
            log.info("Mengambil screenshot untuk {}", TestListener.getTestName(result));
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
        } catch (WebDriverException e) {
            log.warn("Screenshot gagal diambil", e);
            return null;
        }
    }
}
