package com.ecommerce.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

/**
 * Home Page - Page Object for Home Screen
 * Main screen after successful login
 * Updated locators based on Flutter Ecommerce app
 */
public class HomePage extends BasePage {

    // ==================== Page Elements ====================
    // Flutter app uses BottomNavigationBar with NavigationDestination

    // Search bar/input in app bar
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Tìm kiếm\")")
    @iOSXCUITFindBy(iOSNsPredicate = "label CONTAINS 'Tìm kiếm'")
    private WebElement searchInput;

    // Cart icon in app bar - use shopping_cart icon or text
    @AndroidFindBy(uiAutomator = "new UiSelector().descriptionContains(\"shopping_cart\")")
    @iOSXCUITFindBy(iOSNsPredicate = "name CONTAINS 'cart'")
    private WebElement cartIcon;

    // Profile icon (usually in bottom navigation or app bar)
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Hồ sơ\")")
    @iOSXCUITFindBy(iOSNsPredicate = "name CONTAINS 'profile'")
    private WebElement profileIcon;

    // Welcome text with user name (if displayed)
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Xin chào\")")
    @iOSXCUITFindBy(iOSNsPredicate = "label CONTAINS 'Xin chào'")
    private WebElement welcomeMessage;

    // Flash Sale section
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Flash Sale\")")
    @iOSXCUITFindBy(iOSNsPredicate = "label CONTAINS 'Flash Sale'")
    private WebElement flashSaleSection;

    // Categories section header
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Danh mục\")")
    @iOSXCUITFindBy(iOSNsPredicate = "label CONTAINS 'Danh mục'")
    private WebElement categoriesSection;

    // Products section (Sản phẩm mới, Bán chạy, etc.)
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Sản phẩm\")")
    @iOSXCUITFindBy(iOSNsPredicate = "label CONTAINS 'Sản phẩm'")
    private WebElement productsSection;

    // Bottom Navigation items - Using textContains for better matching with Flutter
    // Home tab - "Trang chủ"
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Trang\").textContains(\"chủ\")")
    @iOSXCUITFindBy(iOSNsPredicate = "label CONTAINS 'Trang'")
    private WebElement navHome;

    // Categories/Danh mục tab - but user main screen doesn't have this
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Danh\").textContains(\"mục\")")
    @iOSXCUITFindBy(iOSNsPredicate = "label CONTAINS 'Danh mục'")
    private WebElement navCategories;

    // Cart/Giỏ hàng tab - "Giỏ hàng"
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Giỏ\")")
    @iOSXCUITFindBy(iOSNsPredicate = "label CONTAINS 'Giỏ hàng'")
    private WebElement navCart;

    // Wishlist/Yêu thích tab
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Yêu\").textContains(\"thích\")")
    @iOSXCUITFindBy(iOSNsPredicate = "label CONTAINS 'Yêu thích'")
    private WebElement navWishlist;

    // Profile/Hồ sơ tab - "Hồ sơ"
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Hồ\").textContains(\"sơ\")")
    @iOSXCUITFindBy(iOSNsPredicate = "label CONTAINS 'Hồ sơ'")
    private WebElement navProfile;

    // Seller Dashboard button (for SELLER role)
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Dashboard\")")
    @iOSXCUITFindBy(iOSNsPredicate = "label CONTAINS 'Dashboard'")
    private WebElement sellerDashboardButton;

    // Seller products management
    @AndroidFindBy(uiAutomator = "new UiSelector().textContains(\"Sản phẩm của tôi\")")
    @iOSXCUITFindBy(iOSNsPredicate = "label CONTAINS 'Sản phẩm của tôi'")
    private WebElement myProductsButton;

    // Notification icon (in app bar)
    @AndroidFindBy(uiAutomator = "new UiSelector().descriptionContains(\"notification\")")
    @iOSXCUITFindBy(iOSNsPredicate = "name CONTAINS 'notification'")
    private WebElement notificationIcon;

    // Cart badge (shows number of items)
    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.TextView\").instance(0)")
    @iOSXCUITFindBy(className = "XCUIElementTypeStaticText")
    private WebElement cartBadge;

    // ==================== Constructor ====================

    public HomePage(AppiumDriver driver) {
        super(driver);
    }

    // ==================== Actions ====================

    /**
     * Search for products
     * 
     * @param keyword Search keyword
     */
    public void searchProduct(String keyword) {
        sendKeys(searchInput, keyword);
        hideKeyboard();
    }

    /**
     * Navigate to cart
     */
    public void goToCart() {
        click(cartIcon);
    }

    /**
     * Navigate to cart via bottom nav
     */
    public void navigateToCart() {
        click(navCart);
    }

    /**
     * Navigate to profile
     */
    public void goToProfile() {
        click(profileIcon);
    }

    /**
     * Navigate to profile via bottom nav
     */
    public void navigateToProfile() {
        click(navProfile);
    }

    /**
     * Navigate to categories via bottom nav
     */
    public void navigateToCategories() {
        click(navCategories);
    }

    /**
     * Navigate to wishlist via bottom nav
     */
    public void navigateToWishlist() {
        click(navWishlist);
    }

    /**
     * Navigate to home via bottom nav
     */
    public void navigateToHome() {
        click(navHome);
    }

    /**
     * Click notification icon
     */
    public void clickNotifications() {
        click(notificationIcon);
    }

    /**
     * Navigate to seller dashboard
     */
    public void goToSellerDashboard() {
        click(sellerDashboardButton);
    }

    /**
     * Click on a product by index
     * 
     * @param index Product index (0-based)
     */
    public void clickProductByIndex(int index) {
        WebElement product = findByAccessibilityId("product_item_" + index);
        click(product);
    }

    /**
     * Click on a product by ID
     * 
     * @param productId Product ID
     */
    public void clickProductById(String productId) {
        WebElement product = findByAccessibilityId("product_item_" + productId);
        click(product);
    }

    // ==================== Verifications ====================

    /**
     * Check if home page is displayed
     * Looks for common elements that appear on home screen
     * 
     * @return true if home page is visible
     */
    public boolean isHomePageDisplayed() {
        try {
            System.out.println("Checking if home page is displayed...");

            // Method 0: Check for Bottom Navigation with multiple items
            // (language-independent)
            // Flutter's BottomNavigationBar typically has 4-5 clickable items
            try {
                java.util.List<org.openqa.selenium.WebElement> bottomNavItems = driver.findElements(
                        io.appium.java_client.AppiumBy.androidUIAutomator(
                                "new UiSelector().className(\"android.view.View\").clickable(true)"));
                // If we find many clickable items (bottom nav + other buttons), likely on home
                if (bottomNavItems.size() >= 5) {
                    System.out.println("Found " + bottomNavItems.size() + " clickable items - likely Home page");
                    // Additional check: look for any image view (product images, banners, etc.)
                    try {
                        java.util.List<org.openqa.selenium.WebElement> images = driver.findElements(
                                io.appium.java_client.AppiumBy.className("android.widget.ImageView"));
                        if (images.size() >= 2) {
                            System.out.println("Found " + images.size() + " images - Home page detected");
                            return true;
                        }
                    } catch (Exception ignored) {
                    }
                }
            } catch (Exception e) {
                System.out.println("Bottom nav items check failed: " + e.getMessage());
            }

            // Method 1: Look for bottom navigation bar area using class
            try {
                WebElement bottomNav = driver.findElement(
                        io.appium.java_client.AppiumBy.androidUIAutomator(
                                "new UiSelector().className(\"android.view.View\").descriptionContains(\"home\")"));
                if (bottomNav.isDisplayed()) {
                    System.out.println("Found bottom nav by description - Home page detected");
                    return true;
                }
            } catch (Exception e) {
                System.out.println("bottomNav by description not found");
            }

            // Method 2: Look for Vietnamese text (Trang chủ, Home)
            String[] homeTexts = { "Trang", "Home", "Hồ sơ", "Profile", "Giỏ hàng", "Cart", "Chat" };
            for (String text : homeTexts) {
                try {
                    WebElement element = driver.findElement(
                            io.appium.java_client.AppiumBy.androidUIAutomator(
                                    "new UiSelector().textContains(\"" + text + "\")"));
                    if (element.isDisplayed()) {
                        System.out.println("Found '" + text + "' text - Home page detected");
                        return true;
                    }
                } catch (Exception e) {
                    // Continue to next text
                }
            }
            System.out.println("No home text found");

            // Method 3: Look for Flash Sale or common sections
            String[] sections = { "Flash", "Sale", "Danh mục", "Categories", "Sản phẩm", "Products" };
            for (String section : sections) {
                try {
                    WebElement element = driver.findElement(
                            io.appium.java_client.AppiumBy.androidUIAutomator(
                                    "new UiSelector().textContains(\"" + section + "\")"));
                    if (element.isDisplayed()) {
                        System.out.println("Found '" + section + "' section - Home page detected");
                        return true;
                    }
                } catch (Exception e) {
                    // Continue to next section
                }
            }
            System.out.println("No sections found");

            // Method 4: Check if login/register elements are NOT present (means we're
            // logged in)
            try {
                WebElement loginElement = driver.findElement(
                        io.appium.java_client.AppiumBy.androidUIAutomator(
                                "new UiSelector().textContains(\"Chào mừng\")"));
                // If we find login page elements, we're NOT on home page
                System.out.println("Found login page element - NOT on home page");
                return false;
            } catch (Exception e) {
                // Login page element not found, check if we have some content
                try {
                    // Check for scrollable content (home page usually has scrollable list)
                    WebElement scrollable = driver.findElement(
                            io.appium.java_client.AppiumBy.androidUIAutomator(
                                    "new UiSelector().scrollable(true)"));
                    if (scrollable.isDisplayed()) {
                        System.out.println("Found scrollable content - Home page detected");
                        return true;
                    }
                } catch (Exception ex) {
                    System.out.println("No scrollable content found");
                }
            }

            System.out.println("No home page elements found!");
            return false;
        } catch (Exception e) {
            System.out.println("Error checking home page: " + e.getMessage());
            return false;
        }
    }

    /**
     * Check if search input is displayed
     * 
     * @return true if search is visible
     */
    public boolean isSearchDisplayed() {
        try {
            return isDisplayed(searchInput, 5);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Check if cart icon is displayed
     * 
     * @return true if cart icon is visible
     */
    public boolean isCartIconDisplayed() {
        try {
            return isDisplayed(cartIcon, 5);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get cart badge count
     * 
     * @return Number of items in cart
     */
    public int getCartBadgeCount() {
        try {
            if (isDisplayed(cartBadge, 3)) {
                String count = getText(cartBadge);
                return Integer.parseInt(count);
            }
        } catch (Exception e) {
            // Badge not visible or invalid count
        }
        return 0;
    }

    /**
     * Get welcome message text
     * 
     * @return Welcome message
     */
    public String getWelcomeMessage() {
        if (isDisplayed(welcomeMessage, 5)) {
            return getText(welcomeMessage);
        }
        return "";
    }

    /**
     * Check if seller dashboard button is visible
     * 
     * @return true if seller has access
     */
    public boolean isSellerDashboardVisible() {
        return isDisplayed(sellerDashboardButton, 5);
    }

    /**
     * Check if categories section is displayed
     * 
     * @return true if categories section is visible
     */
    public boolean isCategoriesSectionDisplayed() {
        return isDisplayed(categoriesSection, 5);
    }

    /**
     * Check if products section is displayed
     * 
     * @return true if products section is visible
     */
    public boolean isProductsSectionDisplayed() {
        return isDisplayed(productsSection, 5);
    }

    /**
     * Perform logout from the app
     * Navigate to profile tab and click logout button
     * 
     * @return true if logout was successful
     */
    public boolean logout() {
        try {
            System.out.println("Performing logout...");

            // Navigate to Profile tab
            navigateToProfile();
            waitForSeconds(2);

            // Scroll to find logout button
            try {
                driver.findElement(io.appium.java_client.AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().textContains(\"Đăng xuất\"))"));
            } catch (Exception e) {
                System.out.println("Scroll not needed or failed: " + e.getMessage());
            }

            waitForSeconds(1);

            // Click logout button
            WebElement logoutButton = driver.findElement(io.appium.java_client.AppiumBy.androidUIAutomator(
                    "new UiSelector().textContains(\"Đăng xuất\")"));
            logoutButton.click();
            waitForSeconds(2);

            // Confirm logout if dialog appears
            try {
                WebElement confirmButton = driver.findElement(io.appium.java_client.AppiumBy.androidUIAutomator(
                        "new UiSelector().textContains(\"Xác nhận\")"));
                confirmButton.click();
                waitForSeconds(2);
            } catch (Exception e) {
                // Try other confirmation button texts
                try {
                    WebElement okButton = driver.findElement(io.appium.java_client.AppiumBy.androidUIAutomator(
                            "new UiSelector().text(\"OK\")"));
                    okButton.click();
                    waitForSeconds(2);
                } catch (Exception ignored) {
                }
            }

            System.out.println("Logout successful");
            return true;
        } catch (Exception e) {
            System.out.println("Logout failed: " + e.getMessage());
            return false;
        }
    }

    /**
     * Wait for specified seconds
     */
    private void waitForSeconds(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
