package com.saucedemo.listeners;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    private static final Logger log = LogManager.getLogger(TestListener.class);

    @Override
    public void onStart(ITestContext context) {
        log.info("===== MULAI: {} =====", context.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        log.info("START  {}", getTestName(result));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        log.info("PASSED {} ({} ms)", getTestName(result), getDuration(result));
    }

    @Override
    public void onTestFailure(ITestResult result) {
        log.error("FAILED {} ({} ms)", getTestName(result), getDuration(result), result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        log.warn("SKIPPED {}", getTestName(result), result.getThrowable());
    }

    @Override
    public void onFinish(ITestContext context) {
        log.info("===== SELESAI: {} | passed: {}, failed: {}, skipped: {} =====",
                context.getName(),
                context.getPassedTests().size(),
                context.getFailedTests().size(),
                context.getSkippedTests().size());
    }

    static String getTestName(ITestResult result) {
        String name = result.getMethod().getMethodName();
        Object[] parameters = result.getParameters();
        return parameters.length > 0 ? name + " - " + parameters[0] : name;
    }

    private long getDuration(ITestResult result) {
        return result.getEndMillis() - result.getStartMillis();
    }
}
