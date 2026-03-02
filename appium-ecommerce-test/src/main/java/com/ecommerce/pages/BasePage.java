package com.ecommerce.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.HasOnScreenKeyboard;
import io.appium.java_client.HidesKeyboard;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Base Page class - Parent class for all Page Objects
 * Contains common methods for interacting with elements
 */
public class BasePage {

    protected AppiumDriver driver;
    protected WebDriverWait wait;
    protected static final int DEFAULT_TIMEOUT = 30;

    public BasePage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(DEFAULT_TIMEOUT)), this);
    }

    /**
     * Wait for element to be visible
     * 
     * @param element WebElement to wait for
     */
    protected void waitForElement(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    /**
     * Wait for element to be visible with custom timeout
     * 
     * @param element        WebElement to wait for
     * @param timeoutSeconds Timeout in seconds
     */
    protected void waitForElement(WebElement element, int timeoutSeconds) {
        new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                .until(ExpectedConditions.visibilityOf(element));
    }

    /**
     * Wait for element to be clickable
     * 
     * @param element WebElement to wait for
     */
    protected void waitForClickable(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    /**
     * Click on element with wait
     * 
     * @param element WebElement to click
     */
    protected void click(WebElement element) {
        waitForClickable(element);
        element.click();
    }

    /**
     * Send keys to element with wait and clear
     * 
     * @param element WebElement to send keys to
     * @param text    Text to enter
     */
    protected void sendKeys(WebElement element, String text) {
        waitForElement(element);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Send keys without clearing first
     * 
     * @param element WebElement to send keys to
     * @param text    Text to enter
     */
    protected void sendKeysWithoutClear(WebElement element, String text) {
        waitForElement(element);
        element.sendKeys(text);
    }

    /**
     * Get text from element with wait
     * 
     * @param element WebElement to get text from
     * @return Element text
     */
    protected String getText(WebElement element) {
        waitForElement(element);
        return element.getText();
    }

    /**
     * Get attribute value from element
     * 
     * @param element   WebElement to get attribute from
     * @param attribute Attribute name
     * @return Attribute value
     */
    protected String getAttribute(WebElement element, String attribute) {
        waitForElement(element);
        return element.getAttribute(attribute);
    }

    /**
     * Check if element is displayed
     * 
     * @param element WebElement to check
     * @return true if displayed
     */
    protected boolean isDisplayed(WebElement element) {
        try {
            waitForElement(element);
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Check if element is displayed with custom timeout
     * 
     * @param element        WebElement to check
     * @param timeoutSeconds Timeout in seconds
     * @return true if displayed
     */
    protected boolean isDisplayed(WebElement element, int timeoutSeconds) {
        try {
            waitForElement(element, timeoutSeconds);
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Check if element is enabled
     * 
     * @param element WebElement to check
     * @return true if enabled
     */
    protected boolean isEnabled(WebElement element) {
        try {
            waitForElement(element);
            return element.isEnabled();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Find element by accessibility ID (cross-platform)
     * 
     * @param accessibilityId Accessibility ID
     * @return WebElement
     */
    protected WebElement findByAccessibilityId(String accessibilityId) {
        return driver.findElement(
                By.xpath("//*[@content-desc='" + accessibilityId + "' or @name='" + accessibilityId + "']"));
    }

    /**
     * Find elements by accessibility ID
     * 
     * @param accessibilityId Accessibility ID
     * @return List of WebElements
     */
    protected List<WebElement> findAllByAccessibilityId(String accessibilityId) {
        return driver.findElements(
                By.xpath("//*[@content-desc='" + accessibilityId + "' or @name='" + accessibilityId + "']"));
    }

    /**
     * Scroll down on screen
     */
    protected void scrollDown() {
        // Implementation depends on platform
        // For Android using UiScrollable or gesture
        // For iOS using swipe gesture
    }

    /**
     * Wait for a specific duration
     * 
     * @param seconds Duration in seconds
     */
    protected void waitFor(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Hide keyboard if visible
     */
    protected void hideKeyboard() {
        try {
            if (driver instanceof HidesKeyboard) {
                ((HidesKeyboard) driver).hideKeyboard();
            }
        } catch (Exception e) {
            // Keyboard not visible, ignore
        }
    }

    /**
     * Navigate back
     */
    protected void navigateBack() {
        driver.navigate().back();
    }

    /**
     * Clear text field
     * 
     * @param element Element to clear
     */
    protected void clearField(WebElement element) {
        waitForElement(element);
        element.clear();
    }
}
