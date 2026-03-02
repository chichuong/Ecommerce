package com.ecommerce.config;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

/**
 * Appium Configuration class for managing driver initialization
 * Supports both Android and iOS platforms (Real devices and Emulators)
 */
public class AppiumConfig {

    private static final String APPIUM_SERVER_URL = "http://127.0.0.1:4723";

    // Android Configuration
    private static final String ANDROID_PLATFORM_NAME = "Android";
    private static final String ANDROID_AUTOMATION_NAME = "UiAutomator2";
    private static final String ANDROID_APP_PACKAGE = "com.example.ecom_frontend";
    private static final String ANDROID_APP_ACTIVITY = ".MainActivity";

    // iOS Configuration
    private static final String IOS_PLATFORM_NAME = "iOS";
    private static final String IOS_AUTOMATION_NAME = "XCUITest";
    private static final String IOS_BUNDLE_ID = "com.example.ecomFrontend";

    /**
     * Initialize Android Driver for real device or emulator
     * 
     * @param appPath Path to the APK file (can be null if app already installed)
     * @return AndroidDriver instance
     */
    public static AndroidDriver initAndroidDriver(String appPath) throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName(ANDROID_PLATFORM_NAME);
        options.setAutomationName(ANDROID_AUTOMATION_NAME);

        // For real device - auto detect, no need to specify device name/version
        // options.setDeviceName("auto"); // Auto detect connected device
        // options.setUdid("your-device-udid"); // Uncomment and set if multiple devices

        // App configuration
        if (appPath != null && !appPath.isEmpty() && new java.io.File(appPath).exists()) {
            options.setApp(appPath);
        } else {
            // If APK not found, assume app is already installed
            options.setAppPackage(ANDROID_APP_PACKAGE);
            options.setAppActivity(ANDROID_APP_ACTIVITY);
        }

        options.setAppPackage(ANDROID_APP_PACKAGE);
        options.setAppActivity(ANDROID_APP_ACTIVITY);
        options.setNoReset(true); // Don't reset app state between sessions
        options.setFullReset(false);
        options.setAutoGrantPermissions(true);
        options.setNewCommandTimeout(Duration.ofSeconds(300));

        // For better stability on real devices
        options.setCapability("skipServerInstallation", false);
        options.setCapability("skipDeviceInitialization", false);
        options.setCapability("ignoreUnimportantViews", true);

        AndroidDriver driver = new AndroidDriver(new URL(APPIUM_SERVER_URL), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        return driver;
    }

    /**
     * Initialize iOS Driver
     * 
     * @param appPath Path to the .app file
     * @return IOSDriver instance
     */
    public static IOSDriver initIOSDriver(String appPath) throws MalformedURLException {
        XCUITestOptions options = new XCUITestOptions();
        options.setPlatformName(IOS_PLATFORM_NAME);
        options.setAutomationName(IOS_AUTOMATION_NAME);

        // For real iOS device - auto detect
        // options.setDeviceName("auto"); // Auto detect connected device
        // options.setUdid("your-device-udid"); // Uncomment and set if multiple devices

        // App configuration
        if (appPath != null && !appPath.isEmpty() && new java.io.File(appPath).exists()) {
            options.setApp(appPath);
        } else {
            // If .app not found, assume app is already installed
            options.setBundleId(IOS_BUNDLE_ID);
        }

        options.setBundleId(IOS_BUNDLE_ID);
        options.setNoReset(true);
        options.setFullReset(false);
        options.setNewCommandTimeout(Duration.ofSeconds(300));

        IOSDriver driver = new IOSDriver(new URL(APPIUM_SERVER_URL), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        return driver;
    }

    /**
     * Initialize driver based on platform parameter
     * 
     * @param platform "android" or "ios"
     * @param appPath  Path to the app file
     * @return AppiumDriver instance
     */
    public static AppiumDriver initDriver(String platform, String appPath) throws MalformedURLException {
        if (platform.equalsIgnoreCase("android")) {
            return initAndroidDriver(appPath);
        } else if (platform.equalsIgnoreCase("ios")) {
            return initIOSDriver(appPath);
        } else {
            throw new IllegalArgumentException("Unsupported platform: " + platform + ". Use 'android' or 'ios'");
        }
    }

    /**
     * Get Appium server URL
     */
    public static String getAppiumServerUrl() {
        return APPIUM_SERVER_URL;
    }
}
