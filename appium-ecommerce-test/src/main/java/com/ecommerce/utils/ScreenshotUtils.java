package com.ecommerce.utils;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Screenshot Utility class for capturing screenshots
 * Used for test evidence and failure documentation
 */
public class ScreenshotUtils {

    private static final String SCREENSHOT_DIR = "test-output/screenshots/";

    /**
     * Capture screenshot and save to file
     * 
     * @param driver         AppiumDriver instance
     * @param screenshotName Name for the screenshot
     * @return Path to saved screenshot
     */
    public static String captureScreenshot(AppiumDriver driver, String screenshotName) {
        try {
            // Create screenshots directory if not exists
            File directory = new File(SCREENSHOT_DIR);
            if (!directory.exists()) {
                directory.mkdirs();
            }

            // Generate unique filename with timestamp
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String fileName = screenshotName + "_" + timestamp + ".png";
            String filePath = SCREENSHOT_DIR + fileName;

            // Capture screenshot
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destFile = new File(filePath);
            FileUtils.copyFile(srcFile, destFile);

            System.out.println("Screenshot saved: " + filePath);
            return filePath;
        } catch (IOException e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
            return null;
        }
    }

    /**
     * Capture screenshot as Base64 string
     * Useful for embedding in reports
     * 
     * @param driver AppiumDriver instance
     * @return Base64 encoded screenshot
     */
    public static String captureScreenshotAsBase64(AppiumDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
    }

    /**
     * Capture screenshot for test failure
     * 
     * @param driver   AppiumDriver instance
     * @param testName Name of the failed test
     * @return Path to saved screenshot
     */
    public static String captureFailureScreenshot(AppiumDriver driver, String testName) {
        String screenshotName = "FAILED_" + testName;
        return captureScreenshot(driver, screenshotName);
    }

    /**
     * Capture screenshot for test success
     * 
     * @param driver   AppiumDriver instance
     * @param testName Name of the passed test
     * @return Path to saved screenshot
     */
    public static String captureSuccessScreenshot(AppiumDriver driver, String testName) {
        String screenshotName = "PASSED_" + testName;
        return captureScreenshot(driver, screenshotName);
    }

    /**
     * Get screenshot directory path
     * 
     * @return Directory path
     */
    public static String getScreenshotDirectory() {
        return SCREENSHOT_DIR;
    }

    /**
     * Clean up old screenshots
     * 
     * @param daysOld Delete screenshots older than this many days
     */
    public static void cleanupOldScreenshots(int daysOld) {
        File directory = new File(SCREENSHOT_DIR);
        if (directory.exists()) {
            long cutoff = System.currentTimeMillis() - (daysOld * 24 * 60 * 60 * 1000L);
            File[] files = directory.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.lastModified() < cutoff) {
                        file.delete();
                    }
                }
            }
        }
    }
}
