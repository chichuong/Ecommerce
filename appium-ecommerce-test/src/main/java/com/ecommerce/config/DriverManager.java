package com.ecommerce.config;

import io.appium.java_client.AppiumDriver;

/**
 * Driver Manager class - Singleton pattern for managing Appium driver instance
 * Thread-safe implementation for parallel test execution
 */
public class DriverManager {

    private static ThreadLocal<AppiumDriver> driverThread = new ThreadLocal<>();
    private static ThreadLocal<String> platformThread = new ThreadLocal<>();

    /**
     * Set driver for current thread
     * 
     * @param driver AppiumDriver instance
     */
    public static void setDriver(AppiumDriver driver) {
        driverThread.set(driver);
    }

    /**
     * Get driver for current thread
     * 
     * @return AppiumDriver instance
     */
    public static AppiumDriver getDriver() {
        return driverThread.get();
    }

    /**
     * Set platform for current thread
     * 
     * @param platform Platform name (android/ios)
     */
    public static void setPlatform(String platform) {
        platformThread.set(platform);
    }

    /**
     * Get platform for current thread
     * 
     * @return Platform name
     */
    public static String getPlatform() {
        return platformThread.get();
    }

    /**
     * Check if platform is Android
     * 
     * @return true if Android
     */
    public static boolean isAndroid() {
        return "android".equalsIgnoreCase(platformThread.get());
    }

    /**
     * Check if platform is iOS
     * 
     * @return true if iOS
     */
    public static boolean isIOS() {
        return "ios".equalsIgnoreCase(platformThread.get());
    }

    /**
     * Quit driver and remove from thread local
     */
    public static void quitDriver() {
        AppiumDriver driver = driverThread.get();
        if (driver != null) {
            driver.quit();
            driverThread.remove();
        }
        platformThread.remove();
    }

    /**
     * Check if driver is active
     * 
     * @return true if driver is initialized and not null
     */
    public static boolean hasDriver() {
        return driverThread.get() != null;
    }
}
