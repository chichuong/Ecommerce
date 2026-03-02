package com.ecommerce.utils;

/**
 * Product Detail Locators - Constants for Product Detail page elements
 * Based on XML dump analysis from ui_add.xml, ui_pd.xml, ui_cart.xml
 * 
 * These locators are designed to be reused across multiple test classes
 */
public class ProductDetailLocators {

    // ==================== PAGE HEADER ====================

    /**
     * Product detail page title
     * content-desc="Chi tiết sản phẩm" bounds="[216,133][600,196]"
     */
    public static final String PAGE_TITLE = "Chi tiết sản phẩm";

    /**
     * Back button (NAF - no content-desc)
     * bounds="[12,92][156,236]"
     */
    public static final int[] BACK_BUTTON_BOUNDS = { 12, 92, 156, 236 };

    /**
     * Chat with seller button
     * content-desc="Chat với người bán" bounds="[648,92][792,236]"
     */
    public static final String CHAT_WITH_SELLER = "Chat với người bán";

    // ==================== PRODUCT INFO ====================

    /**
     * Product image (scrollable)
     * class="android.widget.ImageView" bounds="[0,248][1080,1148]"
     */
    public static final String PRODUCT_IMAGE = "new UiSelector().className(\"android.widget.ImageView\").bounds(\"[0,248][1080,1148]\")";

    /**
     * Product name pattern
     * Contains Vietnamese text with product description
     * Examples from XML:
     * - "Mũ lưỡi trai Travel 500 Trucker - Xanh dương đậm"
     * - "Balo leo núi trẻ em 7L - MH100 hồng"
     */
    public static final String PRODUCT_NAME_PATTERN = "new UiSelector().className(\"android.view.View\").descriptionMatches(\"[A-Za-zÀ-ỹ].*\").focusable(true)";

    /**
     * Product price pattern
     * Format: "199.000 ₫" or "109.000 ₫"
     */
    public static final String PRODUCT_PRICE_PATTERN = "new UiSelector().descriptionMatches(\"[0-9]+\\\\.?[0-9]*.*₫\")";

    /**
     * Product rating
     * content-desc="0.0" or other decimal
     */
    public static final String RATING_PATTERN = "new UiSelector().descriptionMatches(\"[0-9]\\\\.[0-9]\")";

    /**
     * Rating label
     * content-desc="đánh giá"
     */
    public static final String RATING_LABEL = "đánh giá";

    /**
     * Stock status pattern
     * Format: "Còn hàng (60 sản phẩm)" or "Còn hàng (48 sản phẩm)"
     */
    public static final String STOCK_STATUS = "new UiSelector().descriptionContains(\"Còn hàng\")";

    /**
     * Description section label
     * content-desc="Mô tả"
     */
    public static final String DESCRIPTION_LABEL = "Mô tả";

    // ==================== SHOP/SELLER INFO ====================

    /**
     * Shop info section
     * Format: "Cửa hàng của {SellerName}\n{Rating}\n{Status}"
     * Example: content-desc="Cửa hàng của Thương Mỹ\n5.0\nOnline"
     */
    public static final String SHOP_INFO = "new UiSelector().descriptionContains(\"Cửa hàng của\")";

    /**
     * Chat button in shop section
     * content-desc="Chat" inside shop info
     */
    public static final String SHOP_CHAT_BUTTON = "Chat";

    // ==================== ACTION BUTTONS ====================

    /**
     * Add to cart button
     * content-desc="Thêm vào giỏ" bounds="[72,2163][516,2307]"
     */
    public static final String ADD_TO_CART_BUTTON = "Thêm vào giỏ";
    public static final int[] ADD_TO_CART_BOUNDS = { 72, 2163, 516, 2307 };

    /**
     * Buy now button
     * content-desc="Mua ngay" bounds="[564,2163][1008,2307]"
     */
    public static final String BUY_NOW_BUTTON = "Mua ngay";
    public static final int[] BUY_NOW_BOUNDS = { 564, 2163, 1008, 2307 };

    // ==================== SCROLL VIEW ====================

    /**
     * ScrollView for product details
     * class="android.widget.ScrollView" bounds="[0,248][1080,2115]"
     */
    public static final String SCROLL_VIEW = "new UiSelector().className(\"android.widget.ScrollView\")";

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
     * Build UiSelector for element by exact content-desc
     * 
     * @param contentDesc Exact content description
     */
    public static String byExactDesc(String contentDesc) {
        return "new UiSelector().description(\"" + contentDesc + "\")";
    }

    /**
     * Build UiSelector for element containing content-desc
     * 
     * @param partialDesc Partial content description
     */
    public static String byPartialDesc(String partialDesc) {
        return "new UiSelector().descriptionContains(\"" + partialDesc + "\")";
    }
}
