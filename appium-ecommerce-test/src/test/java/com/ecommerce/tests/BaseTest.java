package com.ecommerce.tests;

import com.ecommerce.config.AppiumConfig;
import com.ecommerce.config.DriverManager;
import com.ecommerce.config.TestConfig;
import com.ecommerce.utils.ScreenshotUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.InteractsWithApps;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.lang.reflect.Method;
import java.net.MalformedURLException;

/**
 * Base Test class - Parent class for all test classes
 * Handles driver setup, teardown, and common test configurations
 */
public class BaseTest {

    protected AppiumDriver driver;
    protected String platform;

    /**
     * Setup method - runs before each test class
     * Initializes the Appium driver based on platform
     */
    @Parameters({ "platform" })
    @BeforeClass(alwaysRun = true)
    public void setUp(@Optional("android") String platform) throws MalformedURLException {
        this.platform = platform;
        System.out.println("=== Starting Test Suite ===");
        System.out.println("Platform: " + platform);

        String appPath = TestConfig.getAppPath(platform);
        System.out.println("App Path: " + appPath);

        driver = AppiumConfig.initDriver(platform, appPath);
        DriverManager.setDriver(driver);
        DriverManager.setPlatform(platform);

        System.out.println("Driver initialized successfully");
    }

    /**
     * Before method - runs before each test method
     * Logs test method name
     */
    @BeforeMethod(alwaysRun = true)
    public void beforeMethod(Method method) {
        System.out.println("\n--- Starting Test: " + method.getName() + " ---");
    }

    /**
     * After method - runs after each test method
     * Captures screenshot on failure
     */
    @AfterMethod(alwaysRun = true)
    public void afterMethod(ITestResult result) {
        String testName = result.getMethod().getMethodName();

        if (result.getStatus() == ITestResult.FAILURE) {
            System.out.println("TEST FAILED: " + testName);
            if (driver != null && TestConfig.isScreenshotOnFailure()) {
                String screenshotPath = ScreenshotUtils.captureFailureScreenshot(driver, testName);
                System.out.println("Failure screenshot saved: " + screenshotPath);
            }
            if (result.getThrowable() != null) {
                System.out.println("Error: " + result.getThrowable().getMessage());
            }
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            System.out.println("TEST PASSED: " + testName);
        } else if (result.getStatus() == ITestResult.SKIP) {
            System.out.println("TEST SKIPPED: " + testName);
        }

        System.out.println("--- End Test: " + testName + " ---\n");
    }

    /**
     * Teardown method - runs after each test class
     * Quits the driver
     */
    @AfterClass(alwaysRun = true)
    public void tearDown() {
        System.out.println("=== Ending Test Suite ===");
        if (driver != null) {
            driver.quit();
            System.out.println("Driver quit successfully");
        }
        DriverManager.quitDriver();
    }

    /**
     * Get current driver instance
     * 
     * @return AppiumDriver
     */
    protected AppiumDriver getDriver() {
        return driver;
    }

    /**
     * Check if current platform is Android
     * 
     * @return true if Android
     */
    protected boolean isAndroid() {
        return "android".equalsIgnoreCase(platform);
    }

    /**
     * Check if current platform is iOS
     * 
     * @return true if iOS
     */
    protected boolean isIOS() {
        return "ios".equalsIgnoreCase(platform);
    }

    /**
     * Wait for specific duration
     * 
     * @param seconds Seconds to wait
     */
    protected void waitFor(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Restart the app
     */
    protected void restartApp() {
        if (driver != null && driver instanceof InteractsWithApps) {
            InteractsWithApps appsDriver = (InteractsWithApps) driver;
            String appPackage = TestConfig.getProperty("android.app.package", "com.example.ecom_frontend");
            appsDriver.terminateApp(appPackage);
            waitFor(2);
            appsDriver.activateApp(appPackage);
            waitFor(3);
        }
    }

    /**
     * Navigate back
     */
    protected void navigateBack() {
        if (driver != null) {
            driver.navigate().back();
        }
    }
}
