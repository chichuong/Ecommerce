package com.ecommerce.utils;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.HidesKeyboard;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Arrays;

/**
 * Login Helper - Utility class for managing login state across tests
 * Reuses TC1 Login credentials and logic for all tests requiring authentication
 * 
 * Usage:
 * 1. Call LoginHelper.ensureLoggedIn(driver) in @BeforeMethod
 * 2. This will check if user is logged in and perform login if needed
 */
public class LoginHelper {

    // Test Data Constants - From TC1 Login Test
    public static final String VALID_EMAIL = "user1@tempmail.vn";
    public static final String VALID_PASSWORD = "123456";

    // Login page elements
    private static final String EMAIL_INPUT = "new UiSelector().className(\"android.widget.EditText\").instance(0)";
    private static final String PASSWORD_INPUT = "new UiSelector().className(\"android.widget.EditText\").instance(1)";
    private static final String LOGIN_BUTTON = "Đăng nhập";

    // Home page elements to verify login success
    private static final String WELCOME_MESSAGE = "new UiSelector().descriptionContains(\"Xin\")";
    private static final String CATEGORIES_SECTION = "new UiSelector().descriptionContains(\"Danh mục\")";
    private static final String PROFILE_TAB = "Hồ sơ";

    /**
     * Ensure user is logged in before test execution
     * This method is idempotent - safe to call multiple times
     * 
     * @param driver AppiumDriver instance
     * @return true if user is logged in (either already or after login)
     */
    public static boolean ensureLoggedIn(AppiumDriver driver) {
        waitFor(driver, 2);

        if (isUserLoggedIn(driver)) {
            System.out.println("[LoginHelper] User is already logged in");
            return true;
        }

        System.out.println("[LoginHelper] User not logged in, performing login...");
        return performLogin(driver);
    }

    /**
     * Check if user is already logged in
     * 
     * @param driver AppiumDriver instance
     * @return true if logged in
     */
    public static boolean isUserLoggedIn(AppiumDriver driver) {
        // Check 1: Welcome message "Xin chào"
        if (isElementPresent(driver, WELCOME_MESSAGE)) {
            System.out.println("[LoginHelper] Found welcome message - user is logged in");
            return true;
        }

        // Check 2: Categories section (only visible on home page after login)
        if (isElementPresent(driver, CATEGORIES_SECTION)) {
            System.out.println("[LoginHelper] Found categories - user is logged in");
            return true;
        }

        // Check 3: Profile tab (bottom navigation)
        try {
            WebElement profileTab = driver.findElement(AppiumBy.accessibilityId(PROFILE_TAB));
            if (profileTab.isDisplayed()) {
                System.out.println("[LoginHelper] Found Profile tab - user is logged in");
                return true;
            }
        } catch (Exception e) {
            // Not found
        }

        return false;
    }

    /**
     * Perform login with TC1 credentials
     * 
     * @param driver AppiumDriver instance
     * @return true if login successful
     */
    public static boolean performLogin(AppiumDriver driver) {
        return performLogin(driver, VALID_EMAIL, VALID_PASSWORD);
    }

    /**
     * Perform login with custom credentials
     * 
     * @param driver   AppiumDriver instance
     * @param email    Email address
     * @param password Password
     * @return true if login successful
     */
    public static boolean performLogin(AppiumDriver driver, String email, String password) {
        try {
            System.out.println("[LoginHelper] === Performing Login ===");
            System.out.println("[LoginHelper] Email: " + email);

            // Step 1: Enter email
            WebElement emailField = driver.findElement(
                    AppiumBy.androidUIAutomator(EMAIL_INPUT));
            emailField.click();
            waitFor(driver, 1);
            emailField.clear();
            emailField.sendKeys(email);
            System.out.println("[LoginHelper] Entered email");

            // Step 2: Enter password
            WebElement passwordField = driver.findElement(
                    AppiumBy.androidUIAutomator(PASSWORD_INPUT));
            passwordField.click();
            waitFor(driver, 1);
            passwordField.clear();
            passwordField.sendKeys(password);
            System.out.println("[LoginHelper] Entered password");

            // Step 3: Hide keyboard
            try {
                if (driver instanceof HidesKeyboard) {
                    ((HidesKeyboard) driver).hideKeyboard();
                }
            } catch (Exception e) {
                // Keyboard may already be hidden
            }
            waitFor(driver, 1);

            // Step 4: Click login button
            WebElement loginBtn = driver.findElement(
                    AppiumBy.accessibilityId(LOGIN_BUTTON));
            loginBtn.click();
            System.out.println("[LoginHelper] Clicked login button");

            // Step 5: Wait and verify login
            waitFor(driver, 5);

            boolean success = isUserLoggedIn(driver);
            if (success) {
                System.out.println("[LoginHelper] === Login Successful ===");
            } else {
                System.out.println("[LoginHelper] === Login Failed ===");
            }

            return success;

        } catch (Exception e) {
            System.out.println("[LoginHelper] Error during login: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Logout current user
     * 
     * @param driver AppiumDriver instance
     */
    public static void logout(AppiumDriver driver) {
        try {
            System.out.println("[LoginHelper] === Performing Logout ===");

            // Check if already logged out
            if (!isUserLoggedIn(driver)) {
                System.out.println("[LoginHelper] User already logged out");
                return;
            }

            // Navigate to Profile tab
            // Use coordinates: [835,2145][1032,2355]
            int profileX = (835 + 1032) / 2;
            int profileY = (2145 + 2355) / 2;
            tapAtCoordinates(driver, profileX, profileY);
            waitFor(driver, 2);

            // Scroll to bottom
            try {
                driver.findElement(AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true)).scrollToEnd(3)"));
                waitFor(driver, 1);
            } catch (Exception e) {
                // Scroll may not be needed
            }

            // Click logout button
            WebElement logoutBtn = driver.findElement(
                    AppiumBy.androidUIAutomator("new UiSelector().descriptionContains(\"xu\")"));
            logoutBtn.click();
            waitFor(driver, 2);

            // Confirm logout in dialog
            try {
                WebElement confirmBtn = driver.findElement(
                        AppiumBy.androidUIAutomator(
                                "new UiSelector().className(\"android.widget.Button\").instance(1)"));
                confirmBtn.click();
                waitFor(driver, 2);
            } catch (Exception e) {
                // No confirmation dialog
            }

            System.out.println("[LoginHelper] === Logout Complete ===");

        } catch (Exception e) {
            System.out.println("[LoginHelper] Error during logout: " + e.getMessage());
        }
    }

    /**
     * Navigate to home page
     * 
     * @param driver AppiumDriver instance
     */
    public static void navigateToHome(AppiumDriver driver) {
        try {
            WebElement homeTab = driver.findElement(
                    AppiumBy.accessibilityId("Trang chủ"));
            homeTab.click();
        } catch (Exception e) {
            // Use coordinates: [48,2145][245,2355]
            int homeX = (48 + 245) / 2;
            int homeY = (2145 + 2355) / 2;
            tapAtCoordinates(driver, homeX, homeY);
        }
        waitFor(driver, 2);
    }

    // ==================== Helper Methods ====================

    private static boolean isElementPresent(AppiumDriver driver, String uiAutomatorSelector) {
        try {
            WebElement element = driver.findElement(
                    AppiumBy.androidUIAutomator(uiAutomatorSelector));
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    private static void waitFor(AppiumDriver driver, int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private static void tapAtCoordinates(AppiumDriver driver, int x, int y) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1);
        tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Arrays.asList(tap));
    }
}
