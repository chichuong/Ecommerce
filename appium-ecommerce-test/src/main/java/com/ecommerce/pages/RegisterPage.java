package com.ecommerce.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

/**
 * Register Page - Page Object for User Registration Screen
 */
public class RegisterPage extends BasePage {

    // ==================== Page Elements ====================

    @AndroidFindBy(accessibility = "register_screen")
    @iOSXCUITFindBy(accessibility = "register_screen")
    private WebElement registerScreen;

    @AndroidFindBy(accessibility = "fullname_input")
    @iOSXCUITFindBy(accessibility = "fullname_input")
    private WebElement fullNameInput;

    @AndroidFindBy(accessibility = "email_input")
    @iOSXCUITFindBy(accessibility = "email_input")
    private WebElement emailInput;

    @AndroidFindBy(accessibility = "password_input")
    @iOSXCUITFindBy(accessibility = "password_input")
    private WebElement passwordInput;

    @AndroidFindBy(accessibility = "confirm_password_input")
    @iOSXCUITFindBy(accessibility = "confirm_password_input")
    private WebElement confirmPasswordInput;

    @AndroidFindBy(accessibility = "phone_input")
    @iOSXCUITFindBy(accessibility = "phone_input")
    private WebElement phoneInput;

    @AndroidFindBy(accessibility = "role_dropdown")
    @iOSXCUITFindBy(accessibility = "role_dropdown")
    private WebElement roleDropdown;

    @AndroidFindBy(accessibility = "register_button")
    @iOSXCUITFindBy(accessibility = "register_button")
    private WebElement registerButton;

    @AndroidFindBy(accessibility = "login_link")
    @iOSXCUITFindBy(accessibility = "login_link")
    private WebElement loginLink;

    @AndroidFindBy(accessibility = "terms_checkbox")
    @iOSXCUITFindBy(accessibility = "terms_checkbox")
    private WebElement termsCheckbox;

    // ==================== Error Elements ====================

    @AndroidFindBy(accessibility = "fullname_error")
    @iOSXCUITFindBy(accessibility = "fullname_error")
    private WebElement fullNameError;

    @AndroidFindBy(accessibility = "email_error")
    @iOSXCUITFindBy(accessibility = "email_error")
    private WebElement emailError;

    @AndroidFindBy(accessibility = "password_error")
    @iOSXCUITFindBy(accessibility = "password_error")
    private WebElement passwordError;

    @AndroidFindBy(accessibility = "confirm_password_error")
    @iOSXCUITFindBy(accessibility = "confirm_password_error")
    private WebElement confirmPasswordError;

    @AndroidFindBy(accessibility = "error_message")
    @iOSXCUITFindBy(accessibility = "error_message")
    private WebElement errorMessage;

    @AndroidFindBy(accessibility = "success_message")
    @iOSXCUITFindBy(accessibility = "success_message")
    private WebElement successMessage;

    // ==================== Constructor ====================

    public RegisterPage(AppiumDriver driver) {
        super(driver);
    }

    // ==================== Actions ====================

    public void enterFullName(String fullName) {
        sendKeys(fullNameInput, fullName);
    }

    public void enterEmail(String email) {
        sendKeys(emailInput, email);
    }

    public void enterPassword(String password) {
        sendKeys(passwordInput, password);
    }

    public void enterConfirmPassword(String confirmPassword) {
        sendKeys(confirmPasswordInput, confirmPassword);
    }

    public void enterPhone(String phone) {
        sendKeys(phoneInput, phone);
    }

    public void selectRole(String role) {
        click(roleDropdown);
        waitFor(1);
        WebElement roleOption = findByAccessibilityId("role_option_" + role);
        click(roleOption);
    }

    public void acceptTerms() {
        click(termsCheckbox);
    }

    public void clickRegisterButton() {
        hideKeyboard();
        click(registerButton);
    }

    public void clickLoginLink() {
        click(loginLink);
    }

    /**
     * Register with basic info
     */
    public void register(String fullName, String email, String password, String confirmPassword) {
        enterFullName(fullName);
        enterEmail(email);
        enterPassword(password);
        enterConfirmPassword(confirmPassword);
        clickRegisterButton();
    }

    /**
     * Register with role selection
     */
    public void registerWithRole(String fullName, String email, String password,
            String confirmPassword, String role) {
        enterFullName(fullName);
        enterEmail(email);
        enterPassword(password);
        enterConfirmPassword(confirmPassword);
        selectRole(role);
        acceptTerms();
        clickRegisterButton();
    }

    // ==================== Verifications ====================

    public boolean isRegisterPageDisplayed() {
        return isDisplayed(registerScreen, 10) || isDisplayed(fullNameInput, 10);
    }

    public boolean isSuccessMessageDisplayed() {
        return isDisplayed(successMessage, 5);
    }

    public String getSuccessMessage() {
        return isSuccessMessageDisplayed() ? getText(successMessage) : "";
    }

    public boolean isErrorMessageDisplayed() {
        return isDisplayed(errorMessage, 3);
    }

    public String getErrorMessage() {
        return isErrorMessageDisplayed() ? getText(errorMessage) : "";
    }

    public boolean isFullNameErrorDisplayed() {
        return isDisplayed(fullNameError, 3);
    }

    public boolean isEmailErrorDisplayed() {
        return isDisplayed(emailError, 3);
    }

    public boolean isPasswordErrorDisplayed() {
        return isDisplayed(passwordError, 3);
    }

    public boolean isConfirmPasswordErrorDisplayed() {
        return isDisplayed(confirmPasswordError, 3);
    }

    public boolean hasAnyValidationError() {
        return isFullNameErrorDisplayed() || isEmailErrorDisplayed() ||
                isPasswordErrorDisplayed() || isConfirmPasswordErrorDisplayed() ||
                isErrorMessageDisplayed();
    }
}
