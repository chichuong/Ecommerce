package com.ecommerce.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Seller Product Page - Page Object for Product Management (CRUD)
 * Handles Create, Read, Update, Delete operations for products
 */
public class SellerProductPage extends BasePage {

    // ==================== Product List Elements ====================

    @AndroidFindBy(accessibility = "seller_products_screen")
    @iOSXCUITFindBy(accessibility = "seller_products_screen")
    private WebElement sellerProductsScreen;

    @AndroidFindBy(accessibility = "add_product_button")
    @iOSXCUITFindBy(accessibility = "add_product_button")
    private WebElement addProductButton;

    @AndroidFindBy(accessibility = "product_list")
    @iOSXCUITFindBy(accessibility = "product_list")
    private WebElement productList;

    @AndroidFindBy(accessibility = "search_product_input")
    @iOSXCUITFindBy(accessibility = "search_product_input")
    private WebElement searchProductInput;

    @AndroidFindBy(accessibility = "empty_products_message")
    @iOSXCUITFindBy(accessibility = "empty_products_message")
    private WebElement emptyProductsMessage;

    @AndroidFindBy(accessibility = "product_count")
    @iOSXCUITFindBy(accessibility = "product_count")
    private WebElement productCount;

    // ==================== Add/Edit Product Form Elements ====================

    @AndroidFindBy(accessibility = "product_form_screen")
    @iOSXCUITFindBy(accessibility = "product_form_screen")
    private WebElement productFormScreen;

    @AndroidFindBy(accessibility = "product_title_input")
    @iOSXCUITFindBy(accessibility = "product_title_input")
    private WebElement titleInput;

    @AndroidFindBy(accessibility = "product_description_input")
    @iOSXCUITFindBy(accessibility = "product_description_input")
    private WebElement descriptionInput;

    @AndroidFindBy(accessibility = "product_price_input")
    @iOSXCUITFindBy(accessibility = "product_price_input")
    private WebElement priceInput;

    @AndroidFindBy(accessibility = "product_stock_input")
    @iOSXCUITFindBy(accessibility = "product_stock_input")
    private WebElement stockInput;

    @AndroidFindBy(accessibility = "discount_input")
    @iOSXCUITFindBy(accessibility = "discount_input")
    private WebElement discountInput;

    @AndroidFindBy(accessibility = "category_dropdown")
    @iOSXCUITFindBy(accessibility = "category_dropdown")
    private WebElement categoryDropdown;

    @AndroidFindBy(accessibility = "image_picker")
    @iOSXCUITFindBy(accessibility = "image_picker")
    private WebElement imagePicker;

    @AndroidFindBy(accessibility = "save_product_button")
    @iOSXCUITFindBy(accessibility = "save_product_button")
    private WebElement saveButton;

    @AndroidFindBy(accessibility = "cancel_button")
    @iOSXCUITFindBy(accessibility = "cancel_button")
    private WebElement cancelButton;

    // ==================== Validation Error Elements ====================

    @AndroidFindBy(accessibility = "title_error")
    @iOSXCUITFindBy(accessibility = "title_error")
    private WebElement titleError;

    @AndroidFindBy(accessibility = "price_error")
    @iOSXCUITFindBy(accessibility = "price_error")
    private WebElement priceError;

    @AndroidFindBy(accessibility = "stock_error")
    @iOSXCUITFindBy(accessibility = "stock_error")
    private WebElement stockError;

    @AndroidFindBy(accessibility = "discount_error")
    @iOSXCUITFindBy(accessibility = "discount_error")
    private WebElement discountError;

    @AndroidFindBy(accessibility = "category_error")
    @iOSXCUITFindBy(accessibility = "category_error")
    private WebElement categoryError;

    // ==================== Dialog Elements ====================

    @AndroidFindBy(accessibility = "delete_confirm_dialog")
    @iOSXCUITFindBy(accessibility = "delete_confirm_dialog")
    private WebElement deleteConfirmDialog;

    @AndroidFindBy(accessibility = "delete_confirm_button")
    @iOSXCUITFindBy(accessibility = "delete_confirm_button")
    private WebElement deleteConfirmButton;

    @AndroidFindBy(accessibility = "delete_cancel_button")
    @iOSXCUITFindBy(accessibility = "delete_cancel_button")
    private WebElement deleteCancelButton;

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

    // ==================== Constructor ====================

    public SellerProductPage(AppiumDriver driver) {
        super(driver);
    }

    // ==================== CREATE Operations ====================

    /**
     * Click Add Product button to open create form
     */
    public void clickAddProduct() {
        click(addProductButton);
    }

    /**
     * Fill product form with all details
     * 
     * @param title       Product title
     * @param description Product description
     * @param price       Product price
     * @param stock       Stock quantity
     * @param discount    Discount percentage
     */
    public void fillProductForm(String title, String description, String price, String stock, String discount) {
        if (title != null && !title.isEmpty()) {
            sendKeys(titleInput, title);
        }
        if (description != null && !description.isEmpty()) {
            sendKeys(descriptionInput, description);
        }
        if (price != null && !price.isEmpty()) {
            sendKeys(priceInput, price);
        }
        if (stock != null && !stock.isEmpty()) {
            sendKeys(stockInput, stock);
        }
        if (discount != null && !discount.isEmpty()) {
            sendKeys(discountInput, discount);
        }
        hideKeyboard();
    }

    /**
     * Select category from dropdown
     * 
     * @param categoryName Category name to select
     */
    public void selectCategory(String categoryName) {
        click(categoryDropdown);
        waitFor(1);
        WebElement categoryOption = findByAccessibilityId("category_option_" + categoryName);
        click(categoryOption);
    }

    /**
     * Click save button to submit form
     */
    public void clickSaveButton() {
        hideKeyboard();
        click(saveButton);
    }

    /**
     * Click cancel button
     */
    public void clickCancelButton() {
        click(cancelButton);
    }

    /**
     * Create a new product with all details
     * 
     * @param title       Product title
     * @param description Product description
     * @param price       Product price
     * @param stock       Stock quantity
     * @param discount    Discount percentage
     */
    public void createProduct(String title, String description, String price, String stock, String discount) {
        clickAddProduct();
        waitFor(1);
        fillProductForm(title, description, price, stock, discount);
        clickSaveButton();
    }

    /**
     * Create product with category selection
     */
    public void createProductWithCategory(String title, String description, String price,
            String stock, String discount, String category) {
        clickAddProduct();
        waitFor(1);
        fillProductForm(title, description, price, stock, discount);
        selectCategory(category);
        clickSaveButton();
    }

    // ==================== READ Operations ====================

    /**
     * Search for products
     * 
     * @param keyword Search keyword
     */
    public void searchProduct(String keyword) {
        sendKeys(searchProductInput, keyword);
        hideKeyboard();
        waitFor(2); // Wait for search results
    }

    /**
     * Get product count from list
     * 
     * @return Number of products displayed
     */
    public int getDisplayedProductCount() {
        try {
            if (isDisplayed(productCount, 3)) {
                String count = getText(productCount);
                return Integer.parseInt(count.replaceAll("[^0-9]", ""));
            }
            List<WebElement> products = findAllByAccessibilityId("product_item");
            return products.size();
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * Click on a product to view details
     * 
     * @param productId Product ID
     */
    public void clickProduct(String productId) {
        WebElement product = findByAccessibilityId("product_item_" + productId);
        click(product);
    }

    // ==================== UPDATE Operations ====================

    /**
     * Click edit button for a specific product
     * 
     * @param productId Product ID
     */
    public void clickEditProduct(String productId) {
        WebElement editButton = findByAccessibilityId("edit_product_" + productId);
        click(editButton);
    }

    /**
     * Update product title
     * 
     * @param productId Product ID
     * @param newTitle  New title
     */
    public void updateProductTitle(String productId, String newTitle) {
        clickEditProduct(productId);
        waitFor(1);
        clearField(titleInput);
        sendKeys(titleInput, newTitle);
        clickSaveButton();
    }

    /**
     * Update product price
     * 
     * @param productId Product ID
     * @param newPrice  New price
     */
    public void updateProductPrice(String productId, String newPrice) {
        clickEditProduct(productId);
        waitFor(1);
        clearField(priceInput);
        sendKeys(priceInput, newPrice);
        clickSaveButton();
    }

    /**
     * Update product stock
     * 
     * @param productId Product ID
     * @param newStock  New stock quantity
     */
    public void updateProductStock(String productId, String newStock) {
        clickEditProduct(productId);
        waitFor(1);
        clearField(stockInput);
        sendKeys(stockInput, newStock);
        clickSaveButton();
    }

    /**
     * Update multiple product fields
     * 
     * @param productId Product ID
     * @param title     New title (null to skip)
     * @param price     New price (null to skip)
     * @param stock     New stock (null to skip)
     */
    public void updateProduct(String productId, String title, String price, String stock) {
        clickEditProduct(productId);
        waitFor(1);

        if (title != null && !title.isEmpty()) {
            clearField(titleInput);
            sendKeys(titleInput, title);
        }
        if (price != null && !price.isEmpty()) {
            clearField(priceInput);
            sendKeys(priceInput, price);
        }
        if (stock != null && !stock.isEmpty()) {
            clearField(stockInput);
            sendKeys(stockInput, stock);
        }

        clickSaveButton();
    }

    // ==================== DELETE Operations ====================

    /**
     * Click delete button for a specific product
     * 
     * @param productId Product ID
     */
    public void clickDeleteProduct(String productId) {
        WebElement deleteButton = findByAccessibilityId("delete_product_" + productId);
        click(deleteButton);
    }

    /**
     * Confirm delete action
     */
    public void confirmDelete() {
        click(deleteConfirmButton);
    }

    /**
     * Cancel delete action
     */
    public void cancelDelete() {
        click(deleteCancelButton);
    }

    /**
     * Delete a product with confirmation
     * 
     * @param productId Product ID
     */
    public void deleteProduct(String productId) {
        clickDeleteProduct(productId);
        waitFor(1);
        confirmDelete();
    }

    /**
     * Delete product and cancel
     * 
     * @param productId Product ID
     */
    public void deleteProductAndCancel(String productId) {
        clickDeleteProduct(productId);
        waitFor(1);
        cancelDelete();
    }

    // ==================== Verification Methods ====================

    /**
     * Check if seller products screen is displayed
     * 
     * @return true if displayed
     */
    public boolean isSellerProductsScreenDisplayed() {
        return isDisplayed(sellerProductsScreen, 10) || isDisplayed(productList, 10);
    }

    /**
     * Check if product form is displayed
     * 
     * @return true if form is visible
     */
    public boolean isProductFormDisplayed() {
        return isDisplayed(productFormScreen, 5) || isDisplayed(titleInput, 5);
    }

    /**
     * Check if product list is displayed
     * 
     * @return true if list is visible
     */
    public boolean isProductListDisplayed() {
        return isDisplayed(productList, 5);
    }

    /**
     * Check if product list is empty
     * 
     * @return true if empty message is displayed
     */
    public boolean isProductListEmpty() {
        return isDisplayed(emptyProductsMessage, 3);
    }

    /**
     * Check if success message is displayed
     * 
     * @return true if success message is visible
     */
    public boolean isSuccessMessageDisplayed() {
        return isDisplayed(successMessage, 5);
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
     * @return true if error is visible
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
     * Check if delete confirmation dialog is displayed
     * 
     * @return true if dialog is visible
     */
    public boolean isDeleteDialogDisplayed() {
        return isDisplayed(deleteConfirmDialog, 3);
    }

    /**
     * Check if title validation error is displayed
     * 
     * @return true if error is visible
     */
    public boolean isTitleErrorDisplayed() {
        return isDisplayed(titleError, 3);
    }

    /**
     * Get title validation error
     * 
     * @return Error message
     */
    public String getTitleError() {
        if (isTitleErrorDisplayed()) {
            return getText(titleError);
        }
        return "";
    }

    /**
     * Check if price validation error is displayed
     * 
     * @return true if error is visible
     */
    public boolean isPriceErrorDisplayed() {
        return isDisplayed(priceError, 3);
    }

    /**
     * Get price validation error
     * 
     * @return Error message
     */
    public String getPriceError() {
        if (isPriceErrorDisplayed()) {
            return getText(priceError);
        }
        return "";
    }

    /**
     * Check if discount validation error is displayed
     * 
     * @return true if error is visible
     */
    public boolean isDiscountErrorDisplayed() {
        return isDisplayed(discountError, 3);
    }

    /**
     * Get discount validation error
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
     * Check if any form validation error is displayed
     * 
     * @return true if any error is visible
     */
    public boolean hasAnyFormError() {
        return isTitleErrorDisplayed() || isPriceErrorDisplayed() ||
                isDiscountErrorDisplayed() || isErrorMessageDisplayed();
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
     * Check if a specific product exists in the list
     * 
     * @param productId Product ID
     * @return true if product is found
     */
    public boolean isProductInList(String productId) {
        try {
            WebElement product = findByAccessibilityId("product_item_" + productId);
            return isDisplayed(product, 3);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get product title from list
     * 
     * @param productId Product ID
     * @return Product title
     */
    public String getProductTitle(String productId) {
        try {
            WebElement titleElement = findByAccessibilityId("product_title_" + productId);
            return getText(titleElement);
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Get product price from list
     * 
     * @param productId Product ID
     * @return Product price
     */
    public String getProductPrice(String productId) {
        try {
            WebElement priceElement = findByAccessibilityId("product_price_" + productId);
            return getText(priceElement);
        } catch (Exception e) {
            return "";
        }
    }
}
