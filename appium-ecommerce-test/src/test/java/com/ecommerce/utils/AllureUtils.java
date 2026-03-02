package com.ecommerce.utils;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import com.ecommerce.config.DriverManager;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.ByteArrayInputStream;

/**
 * Allure Helper Utilities
 * Provides methods to add steps, attachments, and links to Allure report
 */
public class AllureUtils {

    /**
     * Add a step to Allure report with emoji
     */
    public static void step(String description) {
        Allure.step("📝 " + description);
        System.out.println("  → " + description);
    }

    /**
     * Add a step with custom status emoji
     */
    public static void stepPass(String description) {
        Allure.step("✅ " + description);
        System.out.println("  ✅ " + description);
    }

    public static void stepFail(String description) {
        Allure.step("❌ " + description);
        System.out.println("  ❌ " + description);
    }

    public static void stepInfo(String description) {
        Allure.step("ℹ️ " + description);
        System.out.println("  ℹ️ " + description);
    }

    public static void stepWarning(String description) {
        Allure.step("⚠️ " + description);
        System.out.println("  ⚠️ " + description);
    }

    /**
     * Take and attach screenshot to current step
     */
    public static void screenshot(String name) {
        try {
            AppiumDriver driver = DriverManager.getDriver();
            if (driver != null) {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                Allure.addAttachment(name, "image/png", new ByteArrayInputStream(screenshot), ".png");
                System.out.println("  📸 Screenshot: " + name);
            }
        } catch (Exception e) {
            System.out.println("  ⚠️ Could not take screenshot: " + e.getMessage());
        }
    }

    /**
     * Attach text content to report
     */
    public static void attachText(String name, String content) {
        Allure.addAttachment(name, "text/plain", content);
    }

    /**
     * Attach JSON content to report
     */
    public static void attachJson(String name, String json) {
        Allure.addAttachment(name, "application/json", json);
    }

    /**
     * Add test parameters to report
     */
    public static void parameter(String name, String value) {
        Allure.parameter(name, value);
    }

    /**
     * Add link to report
     */
    public static void link(String name, String url) {
        Allure.link(name, url);
    }

    /**
     * Add issue link
     */
    public static void issue(String issueId) {
        Allure.issue(issueId, "https://github.com/yourproject/issues/" + issueId);
    }

    /**
     * Add TMS link
     */
    public static void tmsLink(String tmsId) {
        Allure.tms(tmsId, "https://yourproject.atlassian.net/browse/" + tmsId);
    }

    /**
     * Log test data
     */
    public static void logTestData(String email, String password) {
        parameter("Email", email);
        parameter("Password", "****" + password.substring(Math.max(0, password.length() - 2)));
        step("Test data prepared - Email: " + email);
    }

    /**
     * Log verification result
     */
    public static void verifyResult(String verification, boolean passed) {
        if (passed) {
            stepPass("Verification PASSED: " + verification);
        } else {
            stepFail("Verification FAILED: " + verification);
        }
    }
}
