package com.ecommerce.listeners;

import com.ecommerce.config.DriverManager;
import io.appium.java_client.AppiumDriver;
import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;

/**
 * Allure TestNG Listener
 * Tự động attach screenshot, log, và thông tin khi test fail/pass/skip
 */
public class AllureListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║         🚀 STARTING TEST SUITE: " + context.getName());
        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║         ✅ FINISHED TEST SUITE: " + context.getName());
        System.out.println("║         Passed: " + context.getPassedTests().size());
        System.out.println("║         Failed: " + context.getFailedTests().size());
        System.out.println("║         Skipped: " + context.getSkippedTests().size());
        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("\n▶️ Starting: " + result.getMethod().getMethodName());
        Allure.step("🏁 Test Started: " + result.getMethod().getDescription());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("✅ PASSED: " + result.getMethod().getMethodName());
        Allure.step("✅ Test Passed Successfully");

        // Attach screenshot on success (optional)
        try {
            attachScreenshot("Success Screenshot");
        } catch (Exception e) {
            // Ignore if can't take screenshot
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("❌ FAILED: " + result.getMethod().getMethodName());

        // Attach screenshot on failure
        try {
            attachScreenshot("Failure Screenshot");
        } catch (Exception e) {
            System.out.println("Could not attach screenshot: " + e.getMessage());
        }

        // Attach error details
        if (result.getThrowable() != null) {
            Allure.step("❌ Error: " + result.getThrowable().getMessage());
            attachText("Error Details", getStackTrace(result.getThrowable()));
        }

        // Attach page source
        try {
            attachPageSource();
        } catch (Exception e) {
            // Ignore
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("⏭️ SKIPPED: " + result.getMethod().getMethodName());
        Allure.step("⏭️ Test Skipped");

        if (result.getThrowable() != null) {
            attachText("Skip Reason", result.getThrowable().getMessage());
        }
    }

    // ==================== Attachment Methods ====================

    @Attachment(value = "{name}", type = "image/png")
    public byte[] attachScreenshot(String name) {
        AppiumDriver driver = DriverManager.getDriver();
        if (driver != null) {
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        }
        return new byte[0];
    }

    @Attachment(value = "{name}", type = "text/plain")
    public String attachText(String name, String text) {
        return text;
    }

    @Attachment(value = "Page Source", type = "text/xml")
    public String attachPageSource() {
        AppiumDriver driver = DriverManager.getDriver();
        if (driver != null) {
            return driver.getPageSource();
        }
        return "Driver not available";
    }

    /**
     * Take screenshot and attach to Allure report
     * Can be called from test methods
     */
    public static void takeScreenshot(String name) {
        try {
            AppiumDriver driver = DriverManager.getDriver();
            if (driver != null) {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                Allure.addAttachment(name, "image/png", new ByteArrayInputStream(screenshot), ".png");
            }
        } catch (Exception e) {
            System.out.println("Screenshot failed: " + e.getMessage());
        }
    }

    /**
     * Log a step to Allure report
     */
    public static void logStep(String stepDescription) {
        Allure.step(stepDescription);
        System.out.println("📝 " + stepDescription);
    }

    private String getStackTrace(Throwable throwable) {
        StringBuilder sb = new StringBuilder();
        sb.append(throwable.toString()).append("\n");
        for (StackTraceElement element : throwable.getStackTrace()) {
            sb.append("\tat ").append(element.toString()).append("\n");
        }
        return sb.toString();
    }
}
