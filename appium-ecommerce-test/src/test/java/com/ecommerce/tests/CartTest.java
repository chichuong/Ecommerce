package com.ecommerce.tests;

import com.ecommerce.pages.CartPage;
import com.ecommerce.pages.HomePage;
import com.ecommerce.pages.LoginPage;
import com.ecommerce.pages.ProductDetailPage;
import com.ecommerce.utils.AllureUtils;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.HidesKeyboard;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.qameta.allure.*;

import java.time.Duration;
import java.util.Arrays;

/**
 * Cart Test Class - Contains all cart CRUD related test cases
 * Tests: Add to cart, Update quantity, Remove from cart, View cart
 * 
 * IMPORTANT: Reuses login from TC1 to ensure user is logged in before cart
 * tests
 */
@Epic("🛒 Ecommerce Mobile App")
@Feature("🛍️ Shopping Cart Module")
public class CartTest extends BaseTest {

    private LoginPage loginPage;
    private HomePage homePage;
    private CartPage cartPage;
    private ProductDetailPage productDetailPage;

    // Test Data Constants - Reuse from LoginTest TC1
    private static final String VALID_EMAIL = "user1@tempmail.vn";
    private static final String VALID_PASSWORD = "123456";

    // Product names from XML analysis
    private static final String PRODUCT_1 = "Mũ lưỡi trai Travel 500 Trucker";
    private static final String PRODUCT_2 = "Balo leo núi trẻ em 7L - MH100 hồng";
    private static final String PRODUCT_3 = "Kính mát hiking chống tia UV MH500";

    // ==================== Setup ====================

    /**
     * Initialize page objects after driver is created by parent class
     * This runs before each test method
     */
    @BeforeMethod(alwaysRun = true)
    public void initPagesAndLogin() {
        // Initialize page objects (driver is already initialized by BaseTest.setUp)
        if (driver != null) {
            loginPage = new LoginPage(driver);
            homePage = new HomePage(driver);
            cartPage = new CartPage(driver);
            productDetailPage = new ProductDetailPage(driver);
        }

        waitFor(2);

        // Check if already logged in, if not perform login
        if (!isUserLoggedIn()) {
            System.out.println("User not logged in, performing login...");
            performLogin();
        } else {
            System.out.println("User already logged in, navigating to home...");
            navigateToHomeIfNeeded();
        }

        waitFor(2);
    }

    // ==================== Login Helper Methods (Reused from TC1)
    // ====================

    /**
     * Check if user is already logged in
     * Look for "Xin chào" or home page elements
     */
    private boolean isUserLoggedIn() {
        try {
            // Method 1: Check for welcome message "Xin chào"
            WebElement welcomeText = driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().descriptionContains(\"Xin\")"));
            if (welcomeText.isDisplayed()) {
                System.out.println("Found 'Xin chào' - User is logged in");
                return true;
            }
        } catch (Exception e) {
            // Not found, continue checking
        }

        try {
            // Method 2: Check for home page elements (Categories, Products)
            WebElement homeElement = driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().descriptionContains(\"Danh mục\")"));
            if (homeElement.isDisplayed()) {
                System.out.println("Found home page element - User is logged in");
                return true;
            }
        } catch (Exception e) {
            // Not found
        }

        try {
            // Method 3: Check for bottom navigation (only visible when logged in)
            WebElement profileTab = driver.findElement(
                    AppiumBy.accessibilityId("Hồ sơ"));
            if (profileTab.isDisplayed()) {
                System.out.println("Found Profile tab - User is logged in");
                return true;
            }
        } catch (Exception e) {
            // Not found
        }

        return false;
    }

    /**
     * Perform login with valid credentials (TC1 reuse)
     */
    private void performLogin() {
        try {
            System.out.println("=== Performing Login with TC1 credentials ===");
            System.out.println("Email: " + VALID_EMAIL);

            // Enter email
            WebElement emailField = driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().className(\"android.widget.EditText\").instance(0)"));
            emailField.click();
            waitFor(1);
            emailField.clear();
            emailField.sendKeys(VALID_EMAIL);
            System.out.println("Entered email");

            // Enter password
            WebElement passwordField = driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().className(\"android.widget.EditText\").instance(1)"));
            passwordField.click();
            waitFor(1);
            passwordField.clear();
            passwordField.sendKeys(VALID_PASSWORD);
            System.out.println("Entered password");

            // Hide keyboard
            try {
                if (driver instanceof HidesKeyboard) {
                    ((HidesKeyboard) driver).hideKeyboard();
                }
            } catch (Exception e) {
                // Keyboard may already be hidden
            }
            waitFor(1);

            // Click login button
            WebElement loginBtn = driver.findElement(
                    AppiumBy.accessibilityId("Đăng nhập"));
            loginBtn.click();
            System.out.println("Clicked login button");

            // Wait for login to complete
            waitFor(5);

            // Verify login success
            Assert.assertTrue(isUserLoggedIn(), "Login failed - user not logged in after login attempt");
            System.out.println("=== Login Successful ===");

        } catch (Exception e) {
            System.out.println("Error during login: " + e.getMessage());
            throw new RuntimeException("Failed to login: " + e.getMessage());
        }
    }

    /**
     * Navigate to home page if not already there
     */
    private void navigateToHomeIfNeeded() {
        try {
            // Click Home tab in bottom navigation
            WebElement homeTab = driver.findElement(
                    AppiumBy.accessibilityId("Trang chủ"));
            homeTab.click();
            waitFor(2);
        } catch (Exception e) {
            // Try by coordinates [48,2145][245,2355]
            tapAtCoordinates(146, 2250);
            waitFor(2);
        }
    }

    // ==================== CART TEST CASES ====================
    // Chỉ có 3 test case chính: THÊM - SỬA - XÓA

    /**
     * TC_CART_001: Thêm sản phẩm vào giỏ hàng
     * Steps:
     * 1. Từ trang chủ, scroll xuống và click vào sản phẩm
     * 2. Click nút "Thêm vào giỏ"
     * 3. Click icon giỏ hàng ở góc trên phải (ui_pd.xml:
     * bounds="[936,92][1080,236]")
     * 4. Xác minh sản phẩm đã được thêm vào giỏ hàng
     */
    @Test(priority = 1, description = "Thêm sản phẩm vào giỏ hàng")
    public void TC_CART_001_AddProductToCart() {
        System.out.println("=== TC_CART_001: Thêm sản phẩm vào giỏ hàng ===");

        // Bước 1: Click vào sản phẩm đầu tiên từ trang chủ
        clickOnFirstProduct();
        waitFor(2);

        // Xác minh đang ở trang chi tiết sản phẩm
        Assert.assertTrue(productDetailPage.isProductDetailDisplayed(),
                "Trang chi tiết sản phẩm phải hiển thị");

        // Lấy tên sản phẩm trước khi thêm
        String productName = getProductNameFromDetail();
        System.out.println("Tên sản phẩm: " + productName);

        // Bước 2: Click "Thêm vào giỏ"
        productDetailPage.clickAddToCart();
        waitFor(3);

        // Bước 3: Click icon giỏ hàng ở góc trên phải
        clickCartIconOnProductDetail();
        waitFor(2);

        // Bước 4: Xác minh sản phẩm đã được thêm
        Assert.assertTrue(cartPage.isCartPageDisplayed(),
                "Trang giỏ hàng phải hiển thị");
        Assert.assertFalse(cartPage.isCartEmptyNew(),
                "Giỏ hàng không được trống sau khi thêm sản phẩm");

        int itemCount = cartPage.getCartItemCountFromHeader();
        Assert.assertTrue(itemCount >= 1, "Giỏ hàng phải có ít nhất 1 sản phẩm");

        String total = cartPage.getTotalPriceNew();
        System.out.println("Tổng tiền: " + total);
        Assert.assertTrue(total.contains("đ"), "Tổng tiền phải chứa ký hiệu tiền tệ");

        System.out.println("=== TC_CART_001 PASSED ===");
    }

    /**
     * TC_CART_002: Sửa số lượng sản phẩm trong giỏ hàng
     * Steps:
     * 1. Đảm bảo giỏ hàng có sản phẩm
     * 2. Click vào sản phẩm trong giỏ hàng để mở chi tiết
     * 3. Thêm sản phẩm thêm 1 lần nữa (tăng số lượng)
     * 4. Xác minh số lượng đã tăng
     */
    @Test(priority = 2, description = "Sửa số lượng sản phẩm trong giỏ hàng")
    public void TC_CART_002_UpdateCartItemQuantity() {
        System.out.println("=== TC_CART_002: Sửa số lượng sản phẩm ===");

        // Đảm bảo có sản phẩm trong giỏ
        ensureCartHasItem();

        // Vào giỏ hàng
        cartPage.navigateToCart();
        waitFor(2);

        // Lấy tổng tiền trước khi sửa
        String totalBefore = cartPage.getTotalPriceNew();
        System.out.println("Tổng tiền trước khi sửa: " + totalBefore);

        // Lấy thông tin số lượng từ cart item
        // Cart item content-desc format: "Tên sản phẩm\nGiá\nSố lượng"
        String[] itemInfo = cartPage.getFirstCartItemInfo();
        int quantityBefore = 1;
        if (itemInfo.length >= 3) {
            try {
                quantityBefore = Integer.parseInt(itemInfo[2].trim());
            } catch (Exception e) {
                quantityBefore = 1;
            }
        }
        System.out.println("Số lượng trước khi sửa: " + quantityBefore);

        // Quay về home và thêm sản phẩm giống (để tăng số lượng)
        navigateToHomeIfNeeded();
        waitFor(2);
        clickOnFirstProduct();
        waitFor(2);
        productDetailPage.clickAddToCart();
        waitFor(3);

        // Quay lại giỏ hàng để kiểm tra
        clickCartIconOnProductDetail();
        waitFor(2);

        // Lấy tổng tiền sau khi sửa
        String totalAfter = cartPage.getTotalPriceNew();
        System.out.println("Tổng tiền sau khi sửa: " + totalAfter);

        // Xác minh số lượng đã tăng (hoặc tổng tiền thay đổi)
        String[] itemInfoAfter = cartPage.getFirstCartItemInfo();
        int quantityAfter = 1;
        if (itemInfoAfter.length >= 3) {
            try {
                quantityAfter = Integer.parseInt(itemInfoAfter[2].trim());
            } catch (Exception e) {
                quantityAfter = 1;
            }
        }
        System.out.println("Số lượng sau khi sửa: " + quantityAfter);

        // Kiểm tra: số lượng tăng hoặc có thêm item mới
        Assert.assertTrue(quantityAfter > quantityBefore || !totalAfter.equals(totalBefore),
                "Số lượng hoặc tổng tiền phải thay đổi sau khi thêm sản phẩm");

        System.out.println("=== TC_CART_002 PASSED ===");
    }

    /**
     * TC_CART_003: Xóa sản phẩm khỏi giỏ hàng
     * Steps:
     * 1. Đảm bảo giỏ hàng có sản phẩm
     * 2. Vuốt trái trên sản phẩm để xóa
     * 3. Xác minh sản phẩm đã bị xóa
     */
    @Test(priority = 3, description = "Xóa sản phẩm khỏi giỏ hàng")
    public void TC_CART_003_RemoveItemFromCart() {
        System.out.println("=== TC_CART_003: Xóa sản phẩm khỏi giỏ hàng ===");

        // Đảm bảo có sản phẩm trong giỏ
        ensureCartHasItem();

        // Vào giỏ hàng
        cartPage.navigateToCart();
        waitFor(2);

        // Lấy số lượng item trước khi xóa
        int countBefore = cartPage.getCartItemCountFromHeader();
        System.out.println("Số sản phẩm trước khi xóa: " + countBefore);

        // Vuốt để xóa
        boolean removed = cartPage.removeCartItemBySwipe();
        waitFor(2);

        // Xác minh đã xóa
        if (countBefore == 1) {
            // Giỏ hàng phải trống hoặc hiện thông báo đã xóa
            Assert.assertTrue(cartPage.isCartEmptyNew() || cartPage.isUndoDeleteMessageShown(),
                    "Giỏ hàng phải trống hoặc hiện thông báo xóa sau khi xóa sản phẩm cuối");
        } else {
            int countAfter = cartPage.getCartItemCountFromHeader();
            System.out.println("Số sản phẩm sau khi xóa: " + countAfter);
            Assert.assertTrue(countAfter < countBefore || cartPage.isUndoDeleteMessageShown(),
                    "Số sản phẩm phải giảm hoặc hiện thông báo undo");
        }

        System.out.println("=== TC_CART_003 PASSED ===");
    }

    // ==================== Helper Methods ====================

    /**
     * Click cart icon on product detail page (top right corner)
     * Từ ui_pd.xml: Button NAF index=4 bounds="[936,92][1080,236]"
     * Không có content-desc, dùng coordinates
     */
    private void clickCartIconOnProductDetail() {
        try {
            System.out.println("Clicking cart icon on product detail page...");
            // Coordinates từ ui_pd.xml: bounds="[936,92][1080,236]"
            // Center: x = (936 + 1080) / 2 = 1008, y = (92 + 236) / 2 = 164
            tapAtCoordinates(1008, 164);
            System.out.println("Clicked cart icon at top right corner");
        } catch (Exception e) {
            System.out.println("Error clicking cart icon: " + e.getMessage());
            // Fallback: Try using navigateToCart
            cartPage.navigateToCart();
        }
    }

    /**
     * Scroll down on home page to see products
     * Sản phẩm ở bounds [48,1213] nên cần scroll xuống
     * ScrollView bounds: [0,0][1080,2145]
     */
    private void scrollDownToProducts() {
        try {
            System.out.println("Scrolling down to see products...");
            // Scroll từ giữa màn hình xuống
            int startX = 540; // giữa màn hình width 1080
            int startY = 1500; // bắt đầu từ dưới
            int endY = 600; // kéo lên trên

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence scroll = new Sequence(finger, 1);
            scroll.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
            scroll.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            scroll.addAction(
                    finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), startX, endY));
            scroll.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            driver.perform(Arrays.asList(scroll));

            waitFor(1);
            System.out.println("Scrolled down to products section");
        } catch (Exception e) {
            System.out.println("Error scrolling: " + e.getMessage());
        }
    }

    /**
     * Click on first product in home page grid
     * Từ ui_home2.xml:
     * - Sản phẩm 1: content-desc="Mũ lưỡi trai Travel 500 Trucker - Xanh dương
     * đậm\n199.000 đ"
     * bounds="[48,1213][522,1890]"
     * class="android.widget.ImageView"
     */
    private void clickOnFirstProduct() {
        try {
            System.out.println("Clicking on first product...");

            // Scroll xuống trước để thấy sản phẩm
            scrollDownToProducts();
            waitFor(1);

            // Tìm sản phẩm bằng content-desc chính xác từ XML
            // content-desc="Mũ lưỡi trai Travel 500 Trucker - Xanh dương đậm\n199.000 đ"
            WebElement product = driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().className(\"android.widget.ImageView\")" +
                                    ".descriptionContains(\"Mũ lưỡi trai Travel 500 Trucker\")"));
            product.click();
            System.out.println("Clicked on product: Mũ lưỡi trai Travel 500 Trucker");
        } catch (Exception e) {
            System.out.println("Error clicking first product by desc: " + e.getMessage());
            // Fallback: tìm bằng pattern chung
            try {
                WebElement product = driver.findElement(
                        AppiumBy.androidUIAutomator(
                                "new UiSelector().className(\"android.widget.ImageView\")" +
                                        ".descriptionContains(\"199.000 đ\")"));
                product.click();
                System.out.println("Clicked on product by price pattern");
            } catch (Exception e2) {
                System.out.println("Fallback to coordinates...");
                // Coordinates từ XML: bounds="[48,1213][522,1890]" -> center (285, 1551)
                tapAtCoordinates(285, 1551);
            }
        }
    }

    /**
     * Click on second product in home page grid
     * Từ ui_home2.xml:
     * - Sản phẩm 2: content-desc="Kính mát hiking chống tia UV MH500 cho người lớn
     * - Đen\n199.000 đ"
     * bounds="[558,1213][1032,1890]"
     * class="android.widget.ImageView"
     */
    private void clickOnSecondProduct() {
        try {
            System.out.println("Clicking on second product...");

            // Scroll xuống trước để thấy sản phẩm
            scrollDownToProducts();
            waitFor(1);

            // Tìm sản phẩm bằng content-desc chính xác từ XML
            // content-desc="Kính mát hiking chống tia UV MH500 cho người lớn - Đen\n199.000
            // đ"
            WebElement product = driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().className(\"android.widget.ImageView\")" +
                                    ".descriptionContains(\"Kính mát hiking chống tia UV MH500\")"));
            product.click();
            System.out.println("Clicked on product: Kính mát hiking chống tia UV MH500");
        } catch (Exception e) {
            System.out.println("Error clicking second product by desc: " + e.getMessage());
            // Fallback: coordinates từ XML: bounds="[558,1213][1032,1890]" -> center (795,
            // 1551)
            tapAtCoordinates(795, 1551);
        }
    }

    /**
     * Get product name from product detail page
     */
    private String getProductNameFromDetail() {
        try {
            // Look for product name in scroll view
            WebElement nameElement = driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().className(\"android.view.View\")" +
                                    ".descriptionMatches(\"[A-Za-zÀ-ỹ].*\").focusable(true).instance(3)"));
            return nameElement.getAttribute("content-desc");
        } catch (Exception e) {
            return "Unknown Product";
        }
    }

    /**
     * Ensure cart has at least one item
     */
    private void ensureCartHasItem() {
        cartPage.navigateToCart();
        waitFor(2);

        if (cartPage.isCartEmptyNew()) {
            System.out.println("Cart is empty, adding item...");
            navigateToHomeIfNeeded();
            waitFor(2);
            clickOnFirstProduct();
            waitFor(2);
            productDetailPage.clickAddToCart();
            waitFor(2);
        }
    }

    /**
     * Clear all items from cart
     */
    private void clearAllCartItems() {
        cartPage.navigateToCart();
        waitFor(2);

        int maxAttempts = 10;
        int attempts = 0;

        while (!cartPage.isCartEmptyNew() && attempts < maxAttempts) {
            System.out.println("Removing item from cart, attempt: " + (attempts + 1));
            cartPage.removeCartItemBySwipe();
            waitFor(2);
            attempts++;
        }

        System.out.println("Cart cleared after " + attempts + " attempts");
    }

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
}
