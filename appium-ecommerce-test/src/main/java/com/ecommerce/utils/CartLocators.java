package com.ecommerce.utils;

/**
 * Cart Locators - Constants for Cart page elements
 * Based on XML dump analysis from ui_cart.xml, ui_cart_full.xml,
 * ui_cart_item.xml, ui_cart2.xml, ui_swipe.xml
 * 
 * These locators are designed to be reused across multiple test classes
 */
public class CartLocators {

    // ==================== CART PAGE HEADER ====================

    /**
     * Cart header with item count
     * Format: "Giỏ hàng\n{count} sản phẩm"
     * Example: content-desc="Giỏ hàng\n1 sản phẩm" bounds="[432,112][648,217]"
     */
    public static final String CART_HEADER_WITH_COUNT = "new UiSelector().descriptionContains(\"sản phẩm\")";

    /**
     * Cart header title only
     * content-desc="Giỏ hàng"
     */
    public static final String CART_HEADER_TITLE = "Giỏ hàng";

    // ==================== CART ITEMS ====================

    /**
     * Cart item - ImageView with product info
     * Format: "ProductName\nPrice\nQuantity"
     * Example: content-desc="Balo leo núi trẻ em 7L - MH100 hồng\n109.000 đ\n1"
     * bounds="[48,296][1032,803]"
     */
    public static final String CART_ITEM = "new UiSelector().className(\"android.widget.ImageView\").descriptionMatches(\".*đ.*\")";

    /**
     * Cart item by product name (partial match)
     * 
     * @param productName Part of product name to match
     */
    public static String cartItemByName(String productName) {
        return "new UiSelector().className(\"android.widget.ImageView\").descriptionContains(\"" + productName + "\")";
    }

    // ==================== EMPTY CART ====================

    /**
     * Empty cart message
     * content-desc="Giỏ hàng trống" bounds="[316,1086][764,1179]"
     */
    public static final String EMPTY_CART_MESSAGE = "Giỏ hàng trống";

    /**
     * Empty cart suggestion message
     * content-desc="Hãy thêm sản phẩm vào giỏ hàng để tiếp tục mua sắm"
     */
    public static final String EMPTY_CART_SUGGESTION = "Hãy thêm sản phẩm vào giỏ hàng";

    /**
     * Explore/Discover button in empty cart
     * content-desc="Khám phá ngay" bounds="[258,1359][822,1515]"
     */
    public static final String EXPLORE_BUTTON = "Khám phá ngay";

    // ==================== PRICES ====================

    /**
     * Price format pattern (matches "109.000 đ" or "0 đ")
     */
    public static final String PRICE_PATTERN = "new UiSelector().descriptionMatches(\"[0-9]+\\\\.?[0-9]* đ\")";

    /**
     * Subtotal label
     * content-desc="Tạm tính"
     */
    public static final String SUBTOTAL_LABEL = "Tạm tính";

    /**
     * Total label
     * content-desc="Tổng cộng"
     */
    public static final String TOTAL_LABEL = "Tổng cộng";

    /**
     * Zero price for empty cart
     * content-desc="0 đ"
     */
    public static final String ZERO_PRICE = "0 đ";

    // ==================== CHECKOUT ====================

    /**
     * Checkout/Order button
     * content-desc="Đặt hàng" class="android.widget.Button"
     * bounds="[657,1946][1032,2096]"
     */
    public static final String CHECKOUT_BUTTON = "Đặt hàng";

    /**
     * Checkout button - UiSelector for finding enabled/disabled state
     */
    public static final String CHECKOUT_BUTTON_SELECTOR = "new UiSelector().descriptionContains(\"Đặt hàng\").className(\"android.widget.Button\")";

    // ==================== CART SECTIONS ====================

    /**
     * Discount code section
     * content-desc="Mã giảm giá" bounds="[48,863][1032,1031]"
     */
    public static final String DISCOUNT_SECTION = "Mã giảm giá";

    /**
     * Shipping method section
     * content-desc="Phương thức vận chuyển" bounds="[48,1079][1032,1247]"
     */
    public static final String SHIPPING_SECTION = "Phương thức vận chuyển";

    /**
     * Payment method section
     * content-desc="Phương thức thanh toán" bounds="[48,1295][1032,1463]"
     */
    public static final String PAYMENT_SECTION = "Phương thức thanh toán";

    // ==================== DELETE/UNDO ====================

    /**
     * Delete notification message
     * Format: 'Đã xóa "ProductName"'
     * Example: content-desc='Đã xóa "Balo leo núi trẻ em 7L - MH100 hồng"'
     */
    public static final String DELETE_MESSAGE = "new UiSelector().descriptionContains(\"Đã xóa\")";

    /**
     * Undo button after deletion
     */
    public static final String UNDO_BUTTON = "new UiSelector().descriptionContains(\"Hoàn tác\")";

    // ==================== BOTTOM NAVIGATION ====================

    /**
     * Home tab
     * content-desc="Trang chủ" bounds="[48,2145][245,2355]"
     */
    public static final String NAV_HOME = "Trang chủ";
    public static final int[] NAV_HOME_BOUNDS = { 48, 2145, 245, 2355 };

    /**
     * Wishlist tab
     * content-desc="Yêu thích" bounds="[245,2145][442,2355]"
     */
    public static final String NAV_WISHLIST = "Yêu thích";
    public static final int[] NAV_WISHLIST_BOUNDS = { 245, 2145, 442, 2355 };

    /**
     * Cart tab
     * content-desc="Giỏ hàng" bounds="[442,2145][638,2355]"
     */
    public static final String NAV_CART = "Giỏ hàng";
    public static final int[] NAV_CART_BOUNDS = { 442, 2145, 638, 2355 };

    /**
     * Chat tab
     * content-desc="Chat" bounds="[638,2145][835,2355]"
     */
    public static final String NAV_CHAT = "Chat";
    public static final int[] NAV_CHAT_BOUNDS = { 638, 2145, 835, 2355 };

    /**
     * Profile tab
     * content-desc="Hồ sơ" bounds="[835,2145][1032,2355]"
     */
    public static final String NAV_PROFILE = "Hồ sơ";
    public static final int[] NAV_PROFILE_BOUNDS = { 835, 2145, 1032, 2355 };

    // ==================== HELPER METHODS ====================

    /**
     * Get center coordinates from bounds array
     * 
     * @param bounds Array of [left, top, right, bottom]
     * @return Array of [centerX, centerY]
     */
    public static int[] getCenterFromBounds(int[] bounds) {
        int centerX = (bounds[0] + bounds[2]) / 2;
        int centerY = (bounds[1] + bounds[3]) / 2;
        return new int[] { centerX, centerY };
    }

    /**
     * Build UiSelector for clickable element with content-desc
     * 
     * @param contentDesc Content description to match
     */
    public static String clickableByDesc(String contentDesc) {
        return "new UiSelector().descriptionContains(\"" + contentDesc + "\").clickable(true)";
    }
}
