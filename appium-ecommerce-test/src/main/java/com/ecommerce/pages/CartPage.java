package com.ecommerce.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

/**
 * Cart Page - Page Object for Shopping Cart Screen
 * Handles cart item operations: add, update quantity, remove
 * 
 * ================== LOCATORS FROM XML ANALYSIS ==================
 * 
 * Cart Page Structure (ui_cart_full.xml, ui_cart_item.xml):
 * - Header: content-desc="Giỏ hàng\n1 sản phẩm" bounds="[432,112][648,217]"
 * - Cart item: class="android.widget.ImageView" content-desc="Balo leo núi trẻ
 * em 7L - MH100 hồng\n109.000 đ\n1"
 * - Discount section: content-desc="Mã giảm giá"
 * - Shipping section: content-desc="Phương thức vận chuyển"
 * - Payment section: content-desc="Phương thức thanh toán"
 * - Subtotal label: content-desc="Tạm tính"
 * - Total label: content-desc="Tổng cộng"
 * - Price values: content-desc="109.000 đ"
 * - Checkout button: content-desc="Đặt hàng" class="android.widget.Button"
 * 
 * Empty Cart (ui_cart2.xml, ui_swipe.xml):
 * - Title: content-desc="Giỏ hàng"
 * - Empty message: content-desc="Giỏ hàng trống"
 * - Explore button: content-desc="Khám phá ngay"
 * - Total: content-desc="0 đ"
 * - Deleted message: content-desc='Đã xóa "Balo leo núi trẻ em 7L - MH100
 * hồng"'
 * 
 * Bottom Navigation:
 * - Home: content-desc="Trang chủ" bounds="[48,2145][245,2355]"
 * - Wishlist: content-desc="Yêu thích" bounds="[245,2145][442,2355]"
 * - Cart: content-desc="Giỏ hàng" bounds="[442,2145][638,2355]"
 * - Chat: content-desc="Chat" bounds="[638,2145][835,2355]"
 * - Profile: content-desc="Hồ sơ" bounds="[835,2145][1032,2355]"
 */
public class CartPage extends BasePage {

    // Screen dimensions from XML analysis
    private static final int SCREEN_WIDTH = 1080;
    private static final int SCREEN_HEIGHT = 2400;

    // ==================== Cart Elements (Old - kept for compatibility)
    // ====================

    @AndroidFindBy(accessibility = "cart_screen")
    @iOSXCUITFindBy(accessibility = "cart_screen")
    private WebElement cartScreen;

    @AndroidFindBy(accessibility = "cart_item_list")
    @iOSXCUITFindBy(accessibility = "cart_item_list")
    private WebElement cartItemList;

    @AndroidFindBy(accessibility = "empty_cart_message")
    @iOSXCUITFindBy(accessibility = "empty_cart_message")
    private WebElement emptyCartMessage;

    @AndroidFindBy(accessibility = "total_price")
    @iOSXCUITFindBy(accessibility = "total_price")
    private WebElement totalPrice;

    @AndroidFindBy(accessibility = "subtotal_price")
    @iOSXCUITFindBy(accessibility = "subtotal_price")
    private WebElement subtotalPrice;

    @AndroidFindBy(accessibility = "discount_amount")
    @iOSXCUITFindBy(accessibility = "discount_amount")
    private WebElement discountAmount;

    @AndroidFindBy(accessibility = "checkout_button")
    @iOSXCUITFindBy(accessibility = "checkout_button")
    private WebElement checkoutButton;

    @AndroidFindBy(accessibility = "clear_cart_button")
    @iOSXCUITFindBy(accessibility = "clear_cart_button")
    private WebElement clearCartButton;

    // ==================== Discount Code Elements ====================

    @AndroidFindBy(accessibility = "discount_code_input")
    @iOSXCUITFindBy(accessibility = "discount_code_input")
    private WebElement discountCodeInput;

    @AndroidFindBy(accessibility = "apply_discount_button")
    @iOSXCUITFindBy(accessibility = "apply_discount_button")
    private WebElement applyDiscountButton;

    @AndroidFindBy(accessibility = "discount_applied_message")
    @iOSXCUITFindBy(accessibility = "discount_applied_message")
    private WebElement discountAppliedMessage;

    @AndroidFindBy(accessibility = "discount_error")
    @iOSXCUITFindBy(accessibility = "discount_error")
    private WebElement discountError;

    // ==================== Confirmation Dialog Elements ====================

    @AndroidFindBy(accessibility = "clear_cart_confirm_button")
    @iOSXCUITFindBy(accessibility = "clear_cart_confirm_button")
    private WebElement clearCartConfirmButton;

    @AndroidFindBy(accessibility = "clear_cart_cancel_button")
    @iOSXCUITFindBy(accessibility = "clear_cart_cancel_button")
    private WebElement clearCartCancelButton;

    @AndroidFindBy(accessibility = "remove_item_confirm_button")
    @iOSXCUITFindBy(accessibility = "remove_item_confirm_button")
    private WebElement removeItemConfirmButton;

    // ==================== Message Elements ====================

    @AndroidFindBy(accessibility = "success_message")
    @iOSXCUITFindBy(accessibility = "success_message")
    private WebElement successMessage;

    @AndroidFindBy(accessibility = "error_message")
    @iOSXCUITFindBy(accessibility = "error_message")
    private WebElement errorMessage;

    @AndroidFindBy(accessibility = "loading_indicator")
    @iOSXCUITFindBy(accessibility = "loading_indicator")
    private WebElement loadingIndicator;

    @AndroidFindBy(accessibility = "cart_item_count")
    @iOSXCUITFindBy(accessibility = "cart_item_count")
    private WebElement cartItemCount;

    // ==================== Constructor ====================

    public CartPage(AppiumDriver driver) {
        super(driver);
    }

    // ==================== NEW METHODS BASED ON XML LOCATORS ====================

    /**
     * Navigate to Cart tab via bottom navigation
     * Cart tab: content-desc="Giỏ hàng" bounds="[442,2145][638,2355]"
     */
    public void navigateToCart() {
        try {
            // Try by accessibility id first
            WebElement cartTab = driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().descriptionContains(\"Giỏ hàng\").clickable(true)"));
            cartTab.click();
            System.out.println("Clicked on Cart tab");
            waitFor(2);
        } catch (Exception e) {
            System.out.println("Error clicking cart tab, trying coordinates...");
            // Use coordinates from XML: bounds="[442,2145][638,2355]"
            int centerX = (442 + 638) / 2; // = 540
            int centerY = (2145 + 2355) / 2; // = 2250
            tapAtCoordinates(centerX, centerY);
            waitFor(2);
        }
    }

    /**
     * Check if cart page header is displayed
     * Header: content-desc contains "Giỏ hàng"
     * 
     * @return true if on cart page
     */
    public boolean isCartPageDisplayed() {
        try {
            WebElement header = driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().descriptionContains(\"Giỏ hàng\").className(\"android.view.View\")"));
            return header.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Check if cart is empty based on XML structure
     * Empty cart has: content-desc="Giỏ hàng trống"
     * 
     * @return true if cart is empty
     */
    public boolean isCartEmptyNew() {
        try {
            WebElement emptyMsg = driver.findElement(
                    AppiumBy.accessibilityId("Giỏ hàng trống"));
            return emptyMsg.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get cart item count from header
     * Header: content-desc="Giỏ hàng\n1 sản phẩm"
     * 
     * @return number of items
     */
    public int getCartItemCountFromHeader() {
        try {
            WebElement header = driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().descriptionContains(\"sản phẩm\")"));
            String desc = header.getAttribute("content-desc");
            // Extract number from "Giỏ hàng\n1 sản phẩm"
            String[] parts = desc.split("\n");
            if (parts.length > 1) {
                String countPart = parts[1]; // "1 sản phẩm"
                return Integer.parseInt(countPart.replaceAll("[^0-9]", ""));
            }
        } catch (Exception e) {
            System.out.println("Error getting cart count: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Get first cart item info
     * Cart item: class="android.widget.ImageView" content-desc="Balo leo núi trẻ em
     * 7L - MH100 hồng\n109.000 đ\n1"
     * 
     * @return array [name, price, quantity]
     */
    public String[] getFirstCartItemInfo() {
        try {
            WebElement item = driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().className(\"android.widget.ImageView\").descriptionMatches(\".*đ.*\")"));
            String desc = item.getAttribute("content-desc");
            // Parse: "Balo leo núi trẻ em 7L - MH100 hồng\n109.000 đ\n1"
            String[] parts = desc.split("\n");
            return parts;
        } catch (Exception e) {
            return new String[] {};
        }
    }

    /**
     * Get total price from cart
     * Total is at: content-desc="Tổng cộng" with value nearby
     * 
     * @return total price string (e.g., "109.000 đ")
     */
    public String getTotalPriceNew() {
        try {
            // Find all elements with price format
            List<WebElement> priceElements = driver.findElements(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().descriptionMatches(\"[0-9]+\\\\.?[0-9]* đ\")"));
            // Last one is usually total
            if (priceElements.size() >= 2) {
                return priceElements.get(priceElements.size() - 1).getAttribute("content-desc");
            } else if (priceElements.size() == 1) {
                return priceElements.get(0).getAttribute("content-desc");
            }
        } catch (Exception e) {
            System.out.println("Error getting total: " + e.getMessage());
        }
        return "0 đ";
    }

    /**
     * Get subtotal price
     * 
     * @return subtotal string
     */
    public String getSubtotalPriceNew() {
        try {
            List<WebElement> priceElements = driver.findElements(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().descriptionMatches(\"[0-9]+\\\\.?[0-9]* đ\")"));
            if (priceElements.size() >= 1) {
                return priceElements.get(0).getAttribute("content-desc");
            }
        } catch (Exception e) {
            System.out.println("Error getting subtotal: " + e.getMessage());
        }
        return "0 đ";
    }

    /**
     * Click checkout/order button
     * Button: content-desc="Đặt hàng" bounds="[657,1946][1032,2096]"
     */
    public void clickCheckoutNew() {
        try {
            WebElement checkoutBtn = driver.findElement(
                    AppiumBy.accessibilityId("Đặt hàng"));
            if (checkoutBtn.isEnabled()) {
                checkoutBtn.click();
                System.out.println("Clicked checkout button");
                waitFor(2);
            } else {
                System.out.println("Checkout button is disabled (cart may be empty)");
            }
        } catch (Exception e) {
            System.out.println("Error clicking checkout: " + e.getMessage());
        }
    }

    /**
     * Check if checkout button is enabled
     * 
     * @return true if enabled
     */
    public boolean isCheckoutButtonEnabledNew() {
        try {
            WebElement checkoutBtn = driver.findElement(
                    AppiumBy.accessibilityId("Đặt hàng"));
            String enabled = checkoutBtn.getAttribute("enabled");
            return "true".equals(enabled);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Click on cart item to view or modify
     * Cart item is ImageView with product info
     */
    public void clickOnCartItem() {
        try {
            WebElement item = driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().className(\"android.widget.ImageView\").descriptionMatches(\".*đ.*\")"));
            item.click();
            waitFor(1);
        } catch (Exception e) {
            System.out.println("Error clicking cart item: " + e.getMessage());
        }
    }

    /**
     * Swipe left on cart item to reveal delete option
     * Item bounds: [48,296][1032,803]
     */
    public void swipeLeftOnCartItem() {
        try {
            WebElement item = driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().className(\"android.widget.ImageView\").descriptionMatches(\".*đ.*\")"));

            // Get item bounds
            String bounds = item.getAttribute("bounds");
            // Parse bounds [48,296][1032,803]
            int startX = 900; // Right side
            int endX = 200; // Left side
            int y = 550; // Middle of item

            swipeHorizontal(startX, endX, y);
            System.out.println("Swiped left on cart item");
            waitFor(1);
        } catch (Exception e) {
            System.out.println("Error swiping: " + e.getMessage());
        }
    }

    /**
     * Swipe right on cart item (to undo or reveal other options)
     */
    public void swipeRightOnCartItem() {
        swipeHorizontal(200, 900, 550);
        waitFor(1);
    }

    /**
     * Remove cart item by swiping
     * 
     * @return true if item removed
     */
    public boolean removeCartItemBySwipe() {
        int itemCountBefore = getCartItemCountFromHeader();
        swipeLeftOnCartItem();
        waitFor(2);

        // Check for delete confirmation or automatic deletion
        try {
            WebElement deleteBtn = driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().descriptionContains(\"Xóa\")"));
            deleteBtn.click();
            waitFor(1);
        } catch (Exception e) {
            // May auto delete without confirmation
        }

        waitFor(2);
        int itemCountAfter = isCartEmptyNew() ? 0 : getCartItemCountFromHeader();
        return itemCountAfter < itemCountBefore;
    }

    /**
     * Check if undo delete message is shown
     * Message: content-desc='Đã xóa "Balo leo núi trẻ em 7L - MH100 hồng"'
     * 
     * @return true if shown
     */
    public boolean isUndoDeleteMessageShown() {
        try {
            WebElement msg = driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().descriptionContains(\"Đã xóa\")"));
            return msg.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Click "Khám phá ngay" button when cart is empty
     */
    public void clickExploreButton() {
        try {
            WebElement exploreBtn = driver.findElement(
                    AppiumBy.accessibilityId("Khám phá ngay"));
            exploreBtn.click();
            waitFor(2);
        } catch (Exception e) {
            System.out.println("Error clicking explore: " + e.getMessage());
        }
    }

    /**
     * Click on "Mã giảm giá" section
     */
    public void clickDiscountSection() {
        try {
            WebElement discountSection = driver.findElement(
                    AppiumBy.accessibilityId("Mã giảm giá"));
            discountSection.click();
            waitFor(1);
        } catch (Exception e) {
            System.out.println("Error clicking discount section: " + e.getMessage());
        }
    }

    /**
     * Click on "Phương thức vận chuyển" section
     */
    public void clickShippingSection() {
        try {
            WebElement shippingSection = driver.findElement(
                    AppiumBy.accessibilityId("Phương thức vận chuyển"));
            shippingSection.click();
            waitFor(1);
        } catch (Exception e) {
            System.out.println("Error clicking shipping section: " + e.getMessage());
        }
    }

    /**
     * Click on "Phương thức thanh toán" section
     */
    public void clickPaymentSection() {
        try {
            WebElement paymentSection = driver.findElement(
                    AppiumBy.accessibilityId("Phương thức thanh toán"));
            paymentSection.click();
            waitFor(1);
        } catch (Exception e) {
            System.out.println("Error clicking payment section: " + e.getMessage());
        }
    }

    // ==================== Bottom Navigation Methods ====================

    /**
     * Navigate to Home tab
     */
    public void navigateToHome() {
        try {
            WebElement homeTab = driver.findElement(
                    AppiumBy.accessibilityId("Trang chủ"));
            homeTab.click();
            waitFor(2);
        } catch (Exception e) {
            // Use coordinates: [48,2145][245,2355]
            tapAtCoordinates(146, 2250);
            waitFor(2);
        }
    }

    /**
     * Navigate to Profile tab
     */
    public void navigateToProfile() {
        try {
            WebElement profileTab = driver.findElement(
                    AppiumBy.accessibilityId("Hồ sơ"));
            profileTab.click();
            waitFor(2);
        } catch (Exception e) {
            // Use coordinates: [835,2145][1032,2355]
            tapAtCoordinates(933, 2250);
            waitFor(2);
        }
    }

    // ==================== Helper Methods ====================

    /**
     * Tap at specific coordinates
     */
    private void tapAtCoordinates(int x, int y) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1);
        tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Arrays.asList(tap));
    }

    /**
     * Swipe horizontally
     */
    private void swipeHorizontal(int startX, int endX, int y) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, y));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(300), PointerInput.Origin.viewport(), endX, y));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Arrays.asList(swipe));
    }

    // ==================== Add to Cart ====================

    /**
     * Add item to cart from product detail page
     * 
     * @param productId Product ID
     */
    public void addToCart(String productId) {
        WebElement addButton = findByAccessibilityId("add_to_cart_" + productId);
        click(addButton);
    }

    /**
     * Add item to cart with specific quantity
     * 
     * @param productId Product ID
     * @param quantity  Quantity to add
     */
    public void addToCartWithQuantity(String productId, int quantity) {
        addToCart(productId);
        waitFor(1);
        // Adjust quantity after adding
        for (int i = 1; i < quantity; i++) {
            increaseQuantity(productId);
        }
    }

    // ==================== Quantity Operations ====================

    /**
     * Increase quantity of item in cart
     * 
     * @param itemId Cart item ID
     */
    public void increaseQuantity(String itemId) {
        WebElement increaseBtn = findByAccessibilityId("increase_qty_" + itemId);
        click(increaseBtn);
        waitFor(1); // Wait for update
    }

    /**
     * Decrease quantity of item in cart
     * 
     * @param itemId Cart item ID
     */
    public void decreaseQuantity(String itemId) {
        WebElement decreaseBtn = findByAccessibilityId("decrease_qty_" + itemId);
        click(decreaseBtn);
        waitFor(1); // Wait for update
    }

    /**
     * Set specific quantity for item
     * 
     * @param itemId         Cart item ID
     * @param targetQuantity Target quantity
     */
    public void setQuantity(String itemId, int targetQuantity) {
        int currentQty = getItemQuantity(itemId);

        if (targetQuantity > currentQty) {
            for (int i = currentQty; i < targetQuantity; i++) {
                increaseQuantity(itemId);
            }
        } else if (targetQuantity < currentQty) {
            for (int i = currentQty; i > targetQuantity; i--) {
                decreaseQuantity(itemId);
            }
        }
    }

    /**
     * Get quantity of item in cart
     * 
     * @param itemId Cart item ID
     * @return Quantity as integer
     */
    public int getItemQuantity(String itemId) {
        try {
            WebElement qtyElement = findByAccessibilityId("item_qty_" + itemId);
            String qtyText = getText(qtyElement);
            return Integer.parseInt(qtyText.replaceAll("[^0-9]", ""));
        } catch (Exception e) {
            return 0;
        }
    }

    // ==================== Remove Operations ====================

    /**
     * Remove item from cart
     * 
     * @param itemId Cart item ID
     */
    public void removeItem(String itemId) {
        WebElement removeBtn = findByAccessibilityId("remove_item_" + itemId);
        click(removeBtn);
        waitFor(1);
        // Confirm removal if dialog appears
        try {
            if (isDisplayed(removeItemConfirmButton, 2)) {
                click(removeItemConfirmButton);
            }
        } catch (Exception e) {
            // No confirmation dialog
        }
    }

    /**
     * Clear all items from cart
     */
    public void clearCart() {
        click(clearCartButton);
        waitFor(1);
        click(clearCartConfirmButton);
    }

    /**
     * Click clear cart but cancel
     */
    public void clearCartAndCancel() {
        click(clearCartButton);
        waitFor(1);
        click(clearCartCancelButton);
    }

    // ==================== Discount Operations ====================

    /**
     * Apply discount code
     * 
     * @param code Discount code
     */
    public void applyDiscountCode(String code) {
        sendKeys(discountCodeInput, code);
        click(applyDiscountButton);
    }

    // ==================== Checkout ====================

    /**
     * Click checkout button
     */
    public void clickCheckout() {
        click(checkoutButton);
    }

    // ==================== Verification Methods ====================

    /**
     * Check if cart screen is displayed
     * 
     * @return true if cart is visible
     */
    public boolean isCartScreenDisplayed() {
        return isDisplayed(cartScreen, 10) || isDisplayed(cartItemList, 10);
    }

    /**
     * Check if cart is empty
     * 
     * @return true if empty message is displayed
     */
    public boolean isCartEmpty() {
        return isDisplayed(emptyCartMessage, 3);
    }

    /**
     * Check if cart has items
     * 
     * @return true if cart has items
     */
    public boolean hasItems() {
        return !isCartEmpty() && isDisplayed(cartItemList, 3);
    }

    /**
     * Get total price text
     * 
     * @return Total price as string
     */
    public String getTotalPrice() {
        if (isDisplayed(totalPrice, 3)) {
            return getText(totalPrice);
        }
        return "0";
    }

    /**
     * Get total price as number
     * 
     * @return Total price as double
     */
    public double getTotalPriceAsNumber() {
        String price = getTotalPrice();
        return Double.parseDouble(price.replaceAll("[^0-9.]", ""));
    }

    /**
     * Get subtotal price text
     * 
     * @return Subtotal as string
     */
    public String getSubtotalPrice() {
        if (isDisplayed(subtotalPrice, 3)) {
            return getText(subtotalPrice);
        }
        return "0";
    }

    /**
     * Get discount amount text
     * 
     * @return Discount amount as string
     */
    public String getDiscountAmount() {
        if (isDisplayed(discountAmount, 3)) {
            return getText(discountAmount);
        }
        return "0";
    }

    /**
     * Get cart item count
     * 
     * @return Number of items in cart
     */
    public int getCartItemCount() {
        try {
            if (isDisplayed(cartItemCount, 3)) {
                String count = getText(cartItemCount);
                return Integer.parseInt(count.replaceAll("[^0-9]", ""));
            }
        } catch (Exception e) {
            // Count element not found
        }
        return 0;
    }

    /**
     * Check if item exists in cart
     * 
     * @param itemId Item ID
     * @return true if item is in cart
     */
    public boolean isItemInCart(String itemId) {
        try {
            WebElement item = findByAccessibilityId("cart_item_" + itemId);
            return isDisplayed(item, 3);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get item name in cart
     * 
     * @param itemId Item ID
     * @return Item name
     */
    public String getItemName(String itemId) {
        try {
            WebElement nameElement = findByAccessibilityId("item_name_" + itemId);
            return getText(nameElement);
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Get item price in cart
     * 
     * @param itemId Item ID
     * @return Item price
     */
    public String getItemPrice(String itemId) {
        try {
            WebElement priceElement = findByAccessibilityId("item_price_" + itemId);
            return getText(priceElement);
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Check if checkout button is enabled
     * 
     * @return true if enabled
     */
    public boolean isCheckoutButtonEnabled() {
        return isEnabled(checkoutButton);
    }

    /**
     * Check if success message is displayed
     * 
     * @return true if success
     */
    public boolean isSuccessMessageDisplayed() {
        return isDisplayed(successMessage, 3);
    }

    /**
     * Get success message text
     * 
     * @return Success message
     */
    public String getSuccessMessage() {
        if (isSuccessMessageDisplayed()) {
            return getText(successMessage);
        }
        return "";
    }

    /**
     * Check if error message is displayed
     * 
     * @return true if error
     */
    public boolean isErrorMessageDisplayed() {
        return isDisplayed(errorMessage, 3);
    }

    /**
     * Get error message text
     * 
     * @return Error message
     */
    public String getErrorMessage() {
        if (isErrorMessageDisplayed()) {
            return getText(errorMessage);
        }
        return "";
    }

    /**
     * Check if discount code was applied successfully
     * 
     * @return true if discount applied
     */
    public boolean isDiscountApplied() {
        return isDisplayed(discountAppliedMessage, 3);
    }

    /**
     * Check if discount code error is displayed
     * 
     * @return true if error
     */
    public boolean isDiscountErrorDisplayed() {
        return isDisplayed(discountError, 3);
    }

    /**
     * Get discount error message
     * 
     * @return Error message
     */
    public String getDiscountError() {
        if (isDiscountErrorDisplayed()) {
            return getText(discountError);
        }
        return "";
    }

    /**
     * Check if loading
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
}
