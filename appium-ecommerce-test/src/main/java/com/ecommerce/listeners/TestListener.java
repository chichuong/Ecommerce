package com.ecommerce.listeners;

import com.ecommerce.config.DriverManager;
import com.ecommerce.utils.ScreenshotUtils;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * Test Listener class for TestNG
 * Handles test lifecycle events
 */
public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("========================================");
        System.out.println("Test Started: " + result.getMethod().getMethodName());
        System.out.println("Description: " + result.getMethod().getDescription());
        System.out.println("========================================");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("✅ Test PASSED: " + result.getMethod().getMethodName());
        long duration = result.getEndMillis() - result.getStartMillis();
        System.out.println("Duration: " + duration + "ms");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("❌ Test FAILED: " + result.getMethod().getMethodName());

        // Capture screenshot on failure
        if (DriverManager.hasDriver()) {
            String screenshotPath = ScreenshotUtils.captureFailureScreenshot(
                    DriverManager.getDriver(),
                    result.getMethod().getMethodName());
            System.out.println("Screenshot saved: " + screenshotPath);
        }

        // Log error details
        Throwable error = result.getThrowable();
        if (error != null) {
            System.out.println("Error Message: " + error.getMessage());
            error.printStackTrace();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("⏭️ Test SKIPPED: " + result.getMethod().getMethodName());
        if (result.getThrowable() != null) {
            System.out.println("Reason: " + result.getThrowable().getMessage());
        }
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        System.out.println("⚠️ Test Failed within success percentage: " + result.getMethod().getMethodName());
    }

    @Override
    public void onStart(ITestContext context) {
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║            TEST SUITE STARTED                              ║");
        System.out.println("║  Suite: " + context.getSuite().getName());
        System.out.println("║  Test: " + context.getName());
        System.out.println("╚══════════════════════════════════════════════════════════╝\n");
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║            TEST SUITE FINISHED                             ║");
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.println("║  Total Tests: " + context.getAllTestMethods().length);
        System.out.println("║  Passed: " + context.getPassedTests().size());
        System.out.println("║  Failed: " + context.getFailedTests().size());
        System.out.println("║  Skipped: " + context.getSkippedTests().size());
        System.out.println("╚══════════════════════════════════════════════════════════╝\n");
    }
}
