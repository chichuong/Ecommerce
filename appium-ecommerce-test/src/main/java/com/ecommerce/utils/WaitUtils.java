package com.ecommerce.utils;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Wait Utility class for handling explicit waits
 */
public class WaitUtils {

    private AppiumDriver driver;
    private WebDriverWait wait;
    private static final int DEFAULT_TIMEOUT = 30;

    public WaitUtils(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
    }

    public WaitUtils(AppiumDriver driver, int timeoutSeconds) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
    }

    /**
     * Wait for element to be visible
     * 
     * @param element WebElement to wait for
     * @return WebElement
     */
    public WebElement waitForVisibility(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    /**
     * Wait for element to be visible with custom timeout
     * 
     * @param element        WebElement to wait for
     * @param timeoutSeconds Timeout in seconds
     * @return WebElement
     */
    public WebElement waitForVisibility(WebElement element, int timeoutSeconds) {
        WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        return customWait.until(ExpectedConditions.visibilityOf(element));
    }

    /**
     * Wait for element to be clickable
     * 
     * @param element WebElement to wait for
     * @return WebElement
     */
    public WebElement waitForClickable(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    /**
     * Wait for element to be clickable with custom timeout
     * 
     * @param element        WebElement to wait for
     * @param timeoutSeconds Timeout in seconds
     * @return WebElement
     */
    public WebElement waitForClickable(WebElement element, int timeoutSeconds) {
        WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        return customWait.until(ExpectedConditions.elementToBeClickable(element));
    }

    /**
     * Wait for element to be invisible/disappear
     * 
     * @param element WebElement to wait for
     * @return true if element is invisible
     */
    public boolean waitForInvisibility(WebElement element) {
        return wait.until(ExpectedConditions.invisibilityOf(element));
    }

    /**
     * Wait for element to contain specific text
     * 
     * @param element WebElement to check
     * @param text    Expected text
     * @return true if text is present
     */
    public boolean waitForTextPresent(WebElement element, String text) {
        return wait.until(ExpectedConditions.textToBePresentInElement(element, text));
    }

    /**
     * Wait for specific duration
     * 
     * @param seconds Duration in seconds
     */
    public void waitFor(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Wait for specific duration in milliseconds
     * 
     * @param milliseconds Duration in milliseconds
     */
    public void waitForMillis(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Wait for element attribute to contain value
     * 
     * @param element   WebElement to check
     * @param attribute Attribute name
     * @param value     Expected value
     * @return true if attribute contains value
     */
    public boolean waitForAttributeContains(WebElement element, String attribute, String value) {
        return wait.until(ExpectedConditions.attributeContains(element, attribute, value));
    }

    /**
     * Wait for element to be selected
     * 
     * @param element WebElement to check
     * @return true if selected
     */
    public boolean waitForSelected(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeSelected(element));
    }

    /**
     * Wait for element count to be a specific number
     * 
     * @param locator By locator
     * @param count   Expected count
     * @return true if count matches
     */
    public boolean waitForElementCount(org.openqa.selenium.By locator, int count) {
        try {
            java.util.List<org.openqa.selenium.WebElement> elements = wait
                    .until(ExpectedConditions.numberOfElementsToBe(locator, count));
            return elements != null && elements.size() == count;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Wait for alert to be present
     * 
     * @return Alert object
     */
    public org.openqa.selenium.Alert waitForAlert() {
        return wait.until(ExpectedConditions.alertIsPresent());
    }
}
