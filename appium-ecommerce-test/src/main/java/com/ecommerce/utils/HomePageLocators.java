package com.ecommerce.utils;

/**
 * Home Page Locators - Constants for Home page elements
 * Based on XML dump analysis from ui_home2.xml
 * 
 * These locators are designed to be reused across multiple test classes
 */
public class HomePageLocators {

    // ==================== BANNER/CAROUSEL ====================

    /**
     * Banner images in horizontal scroll
     * Examples: "Chạy Bộ", "Đồ Mùa Đông", "Giày Chạy Bộ"
     */
    public static final String BANNER_SCROLL = "new UiSelector().className(\"android.view.View\").scrollable(true).bounds(\"[0,0][1080,241]\")";

    /**
     * Banner item by name
     * 
     * @param bannerName Banner title
     */
    public static String bannerByName(String bannerName) {
        return "new UiSelector().className(\"android.widget.ImageView\").descriptionContains(\"" + bannerName + "\")";
    }

    // ==================== CATEGORIES SECTION ====================

    /**
     * Categories section title
     * content-desc="Danh mục" bounds="[48,430][297,508]"
     */
    public static final String CATEGORIES_TITLE = "Danh mục";

    /**
     * See all categories button
     * content-desc="Xem tất cả" bounds="[756,397][1032,541]"
     */
    public static final String SEE_ALL_CATEGORIES = "Xem tất cả";

    /**
     * Category items - scroll horizontally
     * Examples: "Nam", "Nữ", "Trẻ Em", "Phụ Kiện Thể Thao"
     */
    public static final String CATEGORY_NAM = "Nam";
    public static final String CATEGORY_NU = "Nữ";
    public static final String CATEGORY_TRE_EM = "Trẻ Em";
    public static final String CATEGORY_PHU_KIEN = "Phụ Kiện Thể Thao";

    /**
     * Category item by name
     * 
     * @param categoryName Category name
     */
    public static String categoryByName(String categoryName) {
        return "new UiSelector().className(\"android.widget.ImageView\").descriptionContains(\"" + categoryName + "\")";
    }

    // ==================== PRODUCTS SECTION ====================

    /**
     * Suggestions section title
     * content-desc="Gợi ý dành cho bạn" bounds="[48,1066][523,1144]"
     */
    public static final String SUGGESTIONS_TITLE = "Gợi ý dành cho bạn";

    /**
     * See all products button
     * content-desc="Xem tất cả" (second instance)
     */
    public static final String SEE_ALL_PRODUCTS = "new UiSelector().descriptionContains(\"Xem tất cả\").instance(1)";

    /**
     * Product item pattern
     * ImageView with format: "ProductName\nPrice đ"
     * Example: content-desc="Mũ lưỡi trai Travel 500 Trucker - Xanh dương
     * đậm\n199.000 đ"
     */
    public static final String PRODUCT_ITEM_PATTERN = "new UiSelector().className(\"android.widget.ImageView\").descriptionContains(\"đ\")";

    /**
     * Product items from XML:
     * - First: "Mũ lưỡi trai Travel 500 Trucker" bounds="[48,1213][522,1890]"
     * - Second: "Kính mát hiking chống tia UV MH500" bounds="[558,1213][1032,1890]"
     * - Third: "Balo leo núi trẻ em 7L - MH100 hồng" bounds="[48,1926][522,2145]"
     * - Fourth: "Balo du lịch nhỏ gọn 10 L" bounds="[558,1926][1032,2145]"
     */
    public static final int[] PRODUCT_1_BOUNDS = { 48, 1213, 522, 1890 };
    public static final int[] PRODUCT_2_BOUNDS = { 558, 1213, 1032, 1890 };
    public static final int[] PRODUCT_3_BOUNDS = { 48, 1926, 522, 2145 };
    public static final int[] PRODUCT_4_BOUNDS = { 558, 1926, 1032, 2145 };

    /**
     * Product by index (0-based)
     * 
     * @param index Product index
     */
    public static String productByIndex(int index) {
        return "new UiSelector().className(\"android.widget.ImageView\").descriptionContains(\"đ\").instance(" + index
                + ")";
    }

    /**
     * Product by partial name
     * 
     * @param productName Part of product name
     */
    public static String productByName(String productName) {
        return "new UiSelector().className(\"android.widget.ImageView\").descriptionContains(\"" + productName + "\")";
    }

    /**
     * Favorite button on product (NAF - no content-desc)
     * bounds inside product card
     */
    public static final String FAVORITE_BUTTON_PATTERN = "new UiSelector().className(\"android.view.View\").clickable(true).focusable(true)";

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
}
