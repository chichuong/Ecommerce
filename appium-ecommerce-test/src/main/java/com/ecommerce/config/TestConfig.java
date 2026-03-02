package com.ecommerce.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Test Configuration class for managing test settings
 * Loads configuration from properties file
 */
public class TestConfig {

    private static Properties properties;
    private static final String CONFIG_FILE = "src/test/resources/config.properties";

    static {
        loadProperties();
    }

    /**
     * Load properties from config file
     */
    private static void loadProperties() {
        properties = new Properties();
        try (FileInputStream fis = new FileInputStream(CONFIG_FILE)) {
            properties.load(fis);
        } catch (IOException e) {
            System.out.println("Warning: Could not load config.properties. Using default values.");
            setDefaultProperties();
        }
    }

    /**
     * Set default properties if config file is not found
     */
    private static void setDefaultProperties() {
        properties.setProperty("platform", "android");
        properties.setProperty("appium.server.url", "http://127.0.0.1:4723");
        properties.setProperty("implicit.wait", "10");
        properties.setProperty("explicit.wait", "30");
        properties.setProperty("android.app.path", "apps/app-debug.apk");
        properties.setProperty("ios.app.path", "apps/Runner.app");
        properties.setProperty("screenshot.on.failure", "true");
        properties.setProperty("base.url", "http://localhost:3000/api");
    }

    /**
     * Get property value by key
     * 
     * @param key Property key
     * @return Property value
     */
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    /**
     * Get property value with default
     * 
     * @param key          Property key
     * @param defaultValue Default value if property not found
     * @return Property value or default
     */
    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    /**
     * Get platform from config or system property
     * 
     * @return Platform name (android/ios)
     */
    public static String getPlatform() {
        String platform = System.getProperty("platform");
        if (platform == null || platform.isEmpty()) {
            platform = getProperty("platform", "android");
        }
        return platform;
    }

    /**
     * Get implicit wait timeout
     * 
     * @return Timeout in seconds
     */
    public static int getImplicitWait() {
        return Integer.parseInt(getProperty("implicit.wait", "10"));
    }

    /**
     * Get explicit wait timeout
     * 
     * @return Timeout in seconds
     */
    public static int getExplicitWait() {
        return Integer.parseInt(getProperty("explicit.wait", "30"));
    }

    /**
     * Get app path based on platform
     * 
     * @param platform Platform name
     * @return App path
     */
    public static String getAppPath(String platform) {
        if ("android".equalsIgnoreCase(platform)) {
            return System.getProperty("user.dir") + "/" + getProperty("android.app.path", "apps/app-debug.apk");
        } else {
            return System.getProperty("user.dir") + "/" + getProperty("ios.app.path", "apps/Runner.app");
        }
    }

    /**
     * Check if screenshot on failure is enabled
     * 
     * @return true if enabled
     */
    public static boolean isScreenshotOnFailure() {
        return Boolean.parseBoolean(getProperty("screenshot.on.failure", "true"));
    }

    /**
     * Get base API URL
     * 
     * @return Base URL
     */
    public static String getBaseUrl() {
        return getProperty("base.url", "http://localhost:3000/api");
    }
}
