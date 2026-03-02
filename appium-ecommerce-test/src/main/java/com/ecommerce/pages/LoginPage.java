package com.ecommerce.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

/**
 * Login Page - Page Object for Login Screen
 * Handles login, validation, and navigation to register
 * Updated locators based on Flutter Ecommerce app
 */
public class LoginPage extends BasePage {

    // ==================== Page Elements ====================
    // Flutter app uses TextField widgets - locate by hint text or class

    // Email input field - find by hint text "Nhập email của bạn"
    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\").instance(0)")
    @iOSXCUITFindBy(className = "XCUIElementTypeTextField")
    private WebElement emailInput;

    // Password input field - find by hint text "Nhập mật khẩu" (second EditText)
    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\").instance(1)")
    @iOSXCUITFindBy(className = "XCUIElementTypeSecureTextField")
    private WebElement passwordInput;

    // Login button - ElevatedButton with text from localization (usually "Đăng
    // nhập")
    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.Button\").instance(0)")
    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`label CONTAINS \"Đăng nhập\" OR label CONTAINS \"Login\"`]")
    private WebElement loginButton;

    // Register link - GestureDetector with text "Đăng ký ngay"
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Đăng ký\")")
    @iOSXCUITFindBy(iOSNsPredicate = "label CONTAINS 'Đăng ký'")
    private WebElement registerLink;

    // Forgot password link - TextButton with text "Quên mật khẩu?"
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Quên mật khẩu\")")
    @iOSXCUITFindBy(iOSNsPredicate = "label CONTAINS 'Quên mật khẩu'")
    private WebElement forgotPasswordLink;

    // Error message - SnackBar content (appears on login failure)
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"com.example.ecom_frontend:id/snackbar_text\")")
    @iOSXCUITFindBy(iOSNsPredicate = "type == 'XCUIElementTypeStaticText'")
    private WebElement errorMessage;

    // Welcome text - "Chào mừng trở lại 👋"
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Chào mừng\")")
    @iOSXCUITFindBy(iOSNsPredicate = "label CONTAINS 'Chào mừng'")
    private WebElement welcomeText;

    // Loading indicator (CircularProgressIndicator)
    @AndroidFindBy(className = "android.widget.ProgressBar")
    @iOSXCUITFindBy(className = "XCUIElementTypeActivityIndicator")
    private WebElement loadingIndicator;

    // Toggle password visibility button (IconButton)
    @AndroidFindBy(uiAutomator = "new UiSelector().descriptionContains(\"visibility\")")
    @iOSXCUITFindBy(iOSNsPredicate = "name CONTAINS 'visibility'")
    private WebElement showPasswordButton;

    // Email validation error (not used in current Flutter app, kept for
    // compatibility)
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Email\")")
    @iOSXCUITFindBy(iOSNsPredicate = "label CONTAINS 'Email'")
    private WebElement emailError;

    // Password validation error (not used in current Flutter app, kept for
    // compatibility)
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Mật khẩu\")")
    @iOSXCUITFindBy(iOSNsPredicate = "label CONTAINS 'Mật khẩu'")
    private WebElement passwordError;

    // ==================== Constructor ====================

    public LoginPage(AppiumDriver driver) {
        super(driver);
    }

    // ==================== Actions ====================

    /**
     * Enter email address
     * 
     * @param email Email address
     */
    public void enterEmail(String email) {
        try {
            System.out.println("Tìm ô nhập email...");
            // Flutter TextField - tìm bằng class EditText
            WebElement emailField = driver.findElement(
                    io.appium.java_client.AppiumBy.androidUIAutomator(
                            "new UiSelector().className(\"android.widget.EditText\").instance(0)"));

            // Click vào ô trước
            System.out.println("Click vào ô email...");
            emailField.click();
            waitFor(1);

            // Clear và nhập
            emailField.clear();
            emailField.sendKeys(email);
            System.out.println("Đã nhập email: " + email);
        } catch (Exception e) {
            System.out.println("Lỗi nhập email: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Enter password
     * 
     * @param password Password
     */
    public void enterPassword(String password) {
        try {
            System.out.println("Tìm ô nhập mật khẩu...");
            // Flutter TextField - tìm bằng class EditText instance thứ 2
            WebElement passwordField = driver.findElement(
                    io.appium.java_client.AppiumBy.androidUIAutomator(
                            "new UiSelector().className(\"android.widget.EditText\").instance(1)"));

            // Click vào ô trước
            System.out.println("Click vào ô mật khẩu...");
            passwordField.click();
            waitFor(1);

            // Clear và nhập
            passwordField.clear();
            passwordField.sendKeys(password);
            System.out.println("Đã nhập mật khẩu");
        } catch (Exception e) {
            System.out.println("Lỗi nhập mật khẩu: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Click login button
     */
    public void clickLoginButton() {
        try {
            // Ẩn bàn phím trước
            hideKeyboard();
            waitFor(2);

            System.out.println("Tìm nút Đăng nhập...");

            WebElement loginBtn = null;

            // Cách 1: Tìm theo content-desc chứa "Đăng nhập" (chính xác từ page source)
            // Nút có: content-desc="Đăng nhập" bounds="[72,1841][1008,2009]"
            try {
                loginBtn = driver.findElement(
                        io.appium.java_client.AppiumBy.accessibilityId("Đăng nhập"));
                System.out.println("Tìm thấy nút bằng accessibilityId 'Đăng nhập'");
            } catch (Exception e1) {
                System.out.println("Không tìm thấy bằng accessibilityId, thử cách khác...");
            }

            // Cách 2: Tìm Button có content-desc chứa "nhập"
            if (loginBtn == null) {
                try {
                    loginBtn = driver.findElement(
                            io.appium.java_client.AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.widget.Button\").descriptionContains(\"nhập\")"));
                    System.out.println("Tìm thấy nút bằng descriptionContains");
                } catch (Exception e2) {
                    System.out.println("Không tìm thấy bằng descriptionContains");
                }
            }

            // Cách 3: Tìm Button thứ 3 (index 8 trong page source - nút đăng nhập)
            if (loginBtn == null) {
                try {
                    // Nút đăng nhập là Button thứ 3 (sau nút show password và nút quên mật khẩu)
                    loginBtn = driver.findElement(
                            io.appium.java_client.AppiumBy.androidUIAutomator(
                                    "new UiSelector().className(\"android.widget.Button\").instance(2)"));
                    System.out.println("Tìm thấy nút bằng Button instance(2)");
                } catch (Exception e3) {
                    System.out.println("Không tìm thấy bằng instance(2)");
                }
            }

            if (loginBtn != null) {
                System.out.println("Bounds của nút: " + loginBtn.getAttribute("bounds"));
                System.out.println("Click vào nút đăng nhập...");
                loginBtn.click();
                waitFor(1);
                System.out.println("Đã bấm nút Đăng nhập");
            } else {
                throw new RuntimeException("Không tìm thấy nút Đăng nhập!");
            }
        } catch (Exception e) {
            System.out.println("Lỗi bấm nút đăng nhập: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Perform login action with credentials
     * 
     * @param email    Email address
     * @param password Password
     */
    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLoginButton();
    }

    /**
     * Click register link
     */
    public void clickRegisterLink() {
        click(registerLink);
    }

    /**
     * Click forgot password link
     */
    public void clickForgotPasswordLink() {
        click(forgotPasswordLink);
    }

    /**
     * Toggle password visibility
     */
    public void togglePasswordVisibility() {
        click(showPasswordButton);
    }

    /**
     * Clear all input fields
     */
    public void clearAllFields() {
        clearField(emailInput);
        clearField(passwordInput);
    }

    // ==================== Verifications ====================

    /**
     * Wait for app to finish loading (no more loading indicator)
     * This is important because Flutter app shows CircularProgressIndicator while
     * checking auth
     */
    public void waitForAppReady() {
        System.out.println("Waiting for app to be ready...");
        int maxWait = 15;
        int waited = 0;

        // Wait for loading indicator to disappear
        while (waited < maxWait) {
            try {
                WebElement loading = driver.findElement(
                        io.appium.java_client.AppiumBy.androidUIAutomator(
                                "new UiSelector().className(\"android.widget.ProgressBar\")"));
                if (loading.isDisplayed()) {
                    System.out.println("Loading indicator still visible, waiting...");
                    waitFor(1);
                    waited++;
                } else {
                    break;
                }
            } catch (Exception e) {
                // No loading indicator found - app is ready
                System.out.println("No loading indicator found - app is ready");
                break;
            }
        }

        // Additional wait for UI to stabilize
        waitFor(2);
        System.out.println("App ready after " + waited + " seconds");
    }

    /**
     * Check if login page is displayed by looking for Welcome text or email input
     * 
     * @return true if login page elements are visible
     */
    public boolean isLoginPageDisplayed() {
        // First wait for app to be ready
        waitForAppReady();

        try {
            System.out.println("Checking for login page elements...");

            // Method 1: Look for Welcome text "Chào mừng" or "Welcome"
            try {
                WebElement welcome = driver.findElement(
                        io.appium.java_client.AppiumBy.androidUIAutomator(
                                "new UiSelector().textContains(\"Chào mừng\")"));
                if (welcome.isDisplayed()) {
                    System.out.println("Found 'Chào mừng' text - Login page detected");
                    return true;
                }
            } catch (Exception e) {
                System.out.println("'Chào mừng' text not found");
            }

            // Method 2: Look for email hint text
            try {
                WebElement emailHint = driver.findElement(
                        io.appium.java_client.AppiumBy.androidUIAutomator(
                                "new UiSelector().textContains(\"email\")"));
                if (emailHint.isDisplayed()) {
                    System.out.println("Found email hint text - Login page detected");
                    return true;
                }
            } catch (Exception e) {
                System.out.println("Email hint not found");
            }

            // Method 3: Look for password hint text
            try {
                WebElement passwordHint = driver.findElement(
                        io.appium.java_client.AppiumBy.androidUIAutomator(
                                "new UiSelector().textContains(\"mật khẩu\")"));
                if (passwordHint.isDisplayed()) {
                    System.out.println("Found 'mật khẩu' text - Login page detected");
                    return true;
                }
            } catch (Exception e) {
                System.out.println("Password hint not found");
            }

            // Method 4: Look for "Đăng nhập" button text
            try {
                WebElement loginText = driver.findElement(
                        io.appium.java_client.AppiumBy.androidUIAutomator(
                                "new UiSelector().textContains(\"Đăng nhập\")"));
                if (loginText.isDisplayed()) {
                    System.out.println("Found 'Đăng nhập' text - Login page detected");
                    return true;
                }
            } catch (Exception e) {
                System.out.println("'Đăng nhập' text not found");
            }

            // Method 5: Look for "Đăng ký" link
            try {
                WebElement registerText = driver.findElement(
                        io.appium.java_client.AppiumBy.androidUIAutomator(
                                "new UiSelector().textContains(\"Đăng ký\")"));
                if (registerText.isDisplayed()) {
                    System.out.println("Found 'Đăng ký' text - Login page detected");
                    return true;
                }
            } catch (Exception e) {
                System.out.println("'Đăng ký' text not found");
            }

            // Method 6: Look for EditText fields (email and password inputs)
            try {
                WebElement editText = driver.findElement(
                        io.appium.java_client.AppiumBy.androidUIAutomator(
                                "new UiSelector().className(\"android.widget.EditText\").instance(0)"));
                if (editText.isDisplayed()) {
                    System.out.println("Found EditText input - Login page detected");
                    return true;
                }
            } catch (Exception e) {
                System.out.println("EditText not found");
            }

            // Debug: Print page source to see what's on screen
            System.out.println("No login page elements found!");
            try {
                String pageSource = driver.getPageSource();
                System.out.println("Page source (first 2000 chars): " +
                        pageSource.substring(0, Math.min(2000, pageSource.length())));
            } catch (Exception e) {
                System.out.println("Could not get page source: " + e.getMessage());
            }

            return false;
        } catch (Exception e) {
            System.out.println("Error checking login page: " + e.getMessage());
            return false;
        }
    }

    /**
     * Check if error message is displayed (SnackBar)
     * 
     * @return true if error message is visible
     */
    public boolean isErrorMessageDisplayed() {
        try {
            return isDisplayed(errorMessage, 3);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get error message text
     * 
     * @return Error message text
     */
    public String getErrorMessage() {
        if (isErrorMessageDisplayed()) {
            return getText(errorMessage);
        }
        return "";
    }

    /**
     * Check if email validation error is displayed
     * 
     * @return true if email error is visible
     */
    public boolean isEmailErrorDisplayed() {
        return isDisplayed(emailError, 3);
    }

    /**
     * Get email validation error text
     * 
     * @return Email error text
     */
    public String getEmailError() {
        if (isEmailErrorDisplayed()) {
            return getText(emailError);
        }
        return "";
    }

    /**
     * Check if password validation error is displayed
     * 
     * @return true if password error is visible
     */
    public boolean isPasswordErrorDisplayed() {
        return isDisplayed(passwordError, 3);
    }

    /**
     * Get password validation error text
     * 
     * @return Password error text
     */
    public String getPasswordError() {
        if (isPasswordErrorDisplayed()) {
            return getText(passwordError);
        }
        return "";
    }

    /**
     * Check if login button is enabled
     * 
     * @return true if login button is enabled
     */
    public boolean isLoginButtonEnabled() {
        return isEnabled(loginButton);
    }

    /**
     * Check if loading indicator is displayed
     * 
     * @return true if loading
     */
    public boolean isLoading() {
        return isDisplayed(loadingIndicator, 2);
    }

    /**
     * Wait for loading to complete
     */
    public void waitForLoadingToComplete() {
        int maxWait = 30;
        int waited = 0;
        while (isLoading() && waited < maxWait) {
            waitFor(1);
            waited++;
        }
    }

    /**
     * Verify any validation error is shown
     * 
     * @return true if any error message is displayed
     */
    public boolean hasAnyValidationError() {
        return isEmailErrorDisplayed() || isPasswordErrorDisplayed() || isErrorMessageDisplayed();
    }
}
