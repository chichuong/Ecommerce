# 📱 Appium Automation Testing - Ecommerce Mobile App

## 📋 Mục lục
1. [Tổng quan dự án](#1-tổng-quan-dự-án)
2. [Kiến trúc ứng dụng](#2-kiến-trúc-ứng-dụng)
3. [Các màn hình chính cần test](#3-các-màn-hình-chính-cần-test)
4. [Test Cases chi tiết](#4-test-cases-chi-tiết)
5. [API Endpoints](#5-api-endpoints)
6. [Hướng dẫn cài đặt Appium](#6-hướng-dẫn-cài-đặt-appium)
7. [Cấu trúc Project Java Appium](#7-cấu-trúc-project-java-appium)
8. [Sample Code Java](#8-sample-code-java)
9. [Prompts gợi ý cho AI](#9-prompts-gợi-ý-cho-ai)

---

## 1. Tổng quan dự án

### 1.1 Thông tin ứng dụng
| Thuộc tính | Giá trị |
|-----------|---------|
| **Tên ứng dụng** | Ecommerce App |
| **Nền tảng** | Flutter (Android/iOS) |
| **Backend** | Node.js + Express.js |
| **Database** | MongoDB |
| **Xác thực** | JWT Token |

### 1.2 Các vai trò người dùng
| Role | Mô tả |
|------|-------|
| `USER` | Khách hàng - mua hàng, đặt đơn |
| `SELLER` | Người bán - quản lý sản phẩm, đơn hàng |
| `ADMIN` | Quản trị viên - quản lý toàn hệ thống |
| `SHIPPER` | Shipper - giao hàng |

### 1.3 Chức năng chính
- ✅ Đăng ký / Đăng nhập / Xác thực OTP
- ✅ Quản lý sản phẩm (CRUD - Thêm/Sửa/Xóa)
- ✅ Giỏ hàng (Thêm/Sửa/Xóa sản phẩm)
- ✅ Đặt hàng và thanh toán
- ✅ Quản lý đơn hàng
- ✅ Đánh giá sản phẩm
- ✅ Wishlist
- ✅ Chat realtime
- ✅ Wallet và VNPay

---

## 2. Kiến trúc ứng dụng

### 2.1 Frontend (Flutter)
```
ecom_frontend/
├── lib/
│   ├── main.dart                 # Entry point
│   ├── app_wrapper.dart          # Auth wrapper & routing
│   ├── screens/
│   │   ├── auth/                 # Login, Register, OTP
│   │   ├── home/                 # Home screen
│   │   ├── product/              # Product details
│   │   ├── cart/                 # Shopping cart
│   │   ├── orders/               # Order management
│   │   ├── seller/               # Seller dashboard
│   │   └── ...
│   ├── models/                   # Data models
│   ├── services/                 # API services
│   ├── providers/                # State management
│   └── widgets/                  # Reusable widgets
```

### 2.2 Backend (Node.js)
```
Ecom_backend/
├── src/
│   ├── server.js                 # Server entry
│   ├── routes/                   # API routes
│   ├── controllers/              # Business logic
│   ├── models/                   # MongoDB models
│   ├── middleware/               # Auth, validation
│   └── services/                 # External services
```

---

## 3. Các màn hình chính cần test

### 3.1 Màn hình Authentication

#### 📱 Login Screen (`login_screen.dart`)
| Element | Locator Type | Locator Value (gợi ý) |
|---------|-------------|----------------------|
| Email Input | AccessibilityId | `email_input` |
| Password Input | AccessibilityId | `password_input` |
| Login Button | AccessibilityId | `login_button` |
| Register Link | AccessibilityId | `register_link` |
| Forgot Password | AccessibilityId | `forgot_password_link` |
| Error Message | AccessibilityId | `error_message` |

**Validation Rules:**
- Email: required, valid email format
- Password: required, min 6 characters

#### 📱 Register Screen (`register_screen.dart`)
| Element | Locator Type | Locator Value (gợi ý) |
|---------|-------------|----------------------|
| Full Name Input | AccessibilityId | `fullname_input` |
| Email Input | AccessibilityId | `email_input` |
| Password Input | AccessibilityId | `password_input` |
| Confirm Password | AccessibilityId | `confirm_password_input` |
| Role Dropdown | AccessibilityId | `role_dropdown` |
| Register Button | AccessibilityId | `register_button` |

### 3.2 Màn hình Product Management (Seller)

#### 📱 Product List Screen (`seller_products_screen.dart`)
| Element | Locator Type | Locator Value (gợi ý) |
|---------|-------------|----------------------|
| Add Product Button | AccessibilityId | `add_product_button` |
| Product List | AccessibilityId | `product_list` |
| Product Item | AccessibilityId | `product_item_{id}` |
| Edit Button | AccessibilityId | `edit_product_{id}` |
| Delete Button | AccessibilityId | `delete_product_{id}` |
| Search Input | AccessibilityId | `search_product_input` |

#### 📱 Add/Edit Product Screen (`add_product_screen.dart`)
| Element | Locator Type | Locator Value (gợi ý) |
|---------|-------------|----------------------|
| Title Input | AccessibilityId | `product_title_input` |
| Description Input | AccessibilityId | `product_description_input` |
| Price Input | AccessibilityId | `product_price_input` |
| Stock Input | AccessibilityId | `product_stock_input` |
| Category Dropdown | AccessibilityId | `category_dropdown` |
| Discount Input | AccessibilityId | `discount_input` |
| Image Picker | AccessibilityId | `image_picker` |
| Save Button | AccessibilityId | `save_product_button` |
| Cancel Button | AccessibilityId | `cancel_button` |

### 3.3 Màn hình Cart

#### 📱 Cart Screen (`cart_screen.dart`)
| Element | Locator Type | Locator Value (gợi ý) |
|---------|-------------|----------------------|
| Cart Item List | AccessibilityId | `cart_item_list` |
| Item Quantity | AccessibilityId | `item_qty_{id}` |
| Increase Qty | AccessibilityId | `increase_qty_{id}` |
| Decrease Qty | AccessibilityId | `decrease_qty_{id}` |
| Remove Item | AccessibilityId | `remove_item_{id}` |
| Total Price | AccessibilityId | `total_price` |
| Checkout Button | AccessibilityId | `checkout_button` |
| Apply Discount | AccessibilityId | `apply_discount` |

---

## 4. Test Cases chi tiết

### 4.1 🔐 TC_LOGIN - Test Cases Đăng nhập

| TC ID | Test Case Name | Precondition | Steps | Expected Result |
|-------|---------------|--------------|-------|-----------------|
| TC_LOGIN_001 | Login với thông tin hợp lệ | Có tài khoản đã đăng ký | 1. Mở app<br>2. Nhập email hợp lệ<br>3. Nhập password hợp lệ<br>4. Nhấn Login | Đăng nhập thành công, chuyển đến Home |
| TC_LOGIN_002 | Login với email sai | Có tài khoản đã đăng ký | 1. Mở app<br>2. Nhập email sai<br>3. Nhập password<br>4. Nhấn Login | Hiển thị lỗi "Email hoặc mật khẩu không đúng" |
| TC_LOGIN_003 | Login với password sai | Có tài khoản đã đăng ký | 1. Mở app<br>2. Nhập email đúng<br>3. Nhập password sai<br>4. Nhấn Login | Hiển thị lỗi "Email hoặc mật khẩu không đúng" |
| TC_LOGIN_004 | Login với email rỗng | N/A | 1. Mở app<br>2. Để trống email<br>3. Nhập password<br>4. Nhấn Login | Hiển thị lỗi validation "Email không được để trống" |
| TC_LOGIN_005 | Login với password rỗng | N/A | 1. Mở app<br>2. Nhập email<br>3. Để trống password<br>4. Nhấn Login | Hiển thị lỗi validation "Mật khẩu không được để trống" |
| TC_LOGIN_006 | Login với email format sai | N/A | 1. Mở app<br>2. Nhập "invalid-email"<br>3. Nhập password<br>4. Nhấn Login | Hiển thị lỗi "Email không hợp lệ" |
| TC_LOGIN_007 | Login với tài khoản chưa verify | Có tài khoản pending | 1. Mở app<br>2. Nhập credentials<br>3. Nhấn Login | Chuyển đến màn hình Verification |

### 4.2 📦 TC_PRODUCT - Test Cases Quản lý sản phẩm (CRUD)

#### Thêm sản phẩm (Create)
| TC ID | Test Case Name | Precondition | Steps | Expected Result |
|-------|---------------|--------------|-------|-----------------|
| TC_PRODUCT_001 | Thêm sản phẩm thành công | Login với SELLER, có Store | 1. Vào Seller Dashboard<br>2. Nhấn "Thêm sản phẩm"<br>3. Điền đầy đủ thông tin<br>4. Nhấn Save | Sản phẩm được tạo, hiển thị trong danh sách |
| TC_PRODUCT_002 | Thêm sản phẩm thiếu title | Login với SELLER | 1. Vào Thêm sản phẩm<br>2. Để trống title<br>3. Điền các trường khác<br>4. Nhấn Save | Hiển thị lỗi "Tên sản phẩm không được để trống" |
| TC_PRODUCT_003 | Thêm sản phẩm với giá âm | Login với SELLER | 1. Vào Thêm sản phẩm<br>2. Nhập giá = -100<br>3. Nhấn Save | Hiển thị lỗi "Giá phải lớn hơn 0" |
| TC_PRODUCT_004 | Thêm sản phẩm với discount > 100 | Login với SELLER | 1. Vào Thêm sản phẩm<br>2. Nhập discount = 150<br>3. Nhấn Save | Hiển thị lỗi "Discount phải từ 0-100%" |

#### Sửa sản phẩm (Update)
| TC ID | Test Case Name | Precondition | Steps | Expected Result |
|-------|---------------|--------------|-------|-----------------|
| TC_PRODUCT_005 | Sửa title sản phẩm | Login với SELLER, có sản phẩm | 1. Vào danh sách sản phẩm<br>2. Nhấn Edit<br>3. Sửa title<br>4. Nhấn Save | Title được cập nhật |
| TC_PRODUCT_006 | Sửa giá sản phẩm | Login với SELLER, có sản phẩm | 1. Vào Edit<br>2. Sửa giá<br>3. Nhấn Save | Giá được cập nhật |
| TC_PRODUCT_007 | Sửa stock quantity | Login với SELLER, có sản phẩm | 1. Vào Edit<br>2. Sửa số lượng<br>3. Nhấn Save | Số lượng được cập nhật |

#### Xóa sản phẩm (Delete)
| TC ID | Test Case Name | Precondition | Steps | Expected Result |
|-------|---------------|--------------|-------|-----------------|
| TC_PRODUCT_008 | Xóa sản phẩm thành công | Login với SELLER, có sản phẩm | 1. Vào danh sách<br>2. Nhấn Delete<br>3. Xác nhận | Sản phẩm bị xóa khỏi danh sách |
| TC_PRODUCT_009 | Hủy xóa sản phẩm | Login với SELLER, có sản phẩm | 1. Vào danh sách<br>2. Nhấn Delete<br>3. Nhấn Hủy | Sản phẩm vẫn còn trong danh sách |

### 4.3 🛒 TC_CART - Test Cases Giỏ hàng

| TC ID | Test Case Name | Precondition | Steps | Expected Result |
|-------|---------------|--------------|-------|-----------------|
| TC_CART_001 | Thêm sản phẩm vào giỏ | Login với USER | 1. Vào Product Detail<br>2. Nhấn Add to Cart | Sản phẩm được thêm vào giỏ |
| TC_CART_002 | Tăng số lượng sản phẩm | Có sản phẩm trong giỏ | 1. Vào Cart<br>2. Nhấn nút + | Số lượng tăng, tổng tiền cập nhật |
| TC_CART_003 | Giảm số lượng sản phẩm | Có sản phẩm qty > 1 | 1. Vào Cart<br>2. Nhấn nút - | Số lượng giảm, tổng tiền cập nhật |
| TC_CART_004 | Xóa sản phẩm khỏi giỏ | Có sản phẩm trong giỏ | 1. Vào Cart<br>2. Nhấn Remove | Sản phẩm bị xóa khỏi giỏ |
| TC_CART_005 | Xóa toàn bộ giỏ hàng | Có nhiều sản phẩm | 1. Vào Cart<br>2. Nhấn Clear All | Giỏ hàng trống |

---

## 5. API Endpoints

### 5.1 Authentication APIs
| Method | Endpoint | Mô tả |
|--------|----------|-------|
| `POST` | `/auth/register` | Đăng ký tài khoản |
| `POST` | `/auth/login` | Đăng nhập |
| `POST` | `/auth/verify-email` | Xác thực OTP |
| `POST` | `/auth/forgot-password` | Quên mật khẩu |
| `POST` | `/auth/logout` | Đăng xuất |

**Login Request:**
```json
{
  "email": "user@example.com",
  "password": "password123"
}
```

**Login Response:**
```json
{
  "access_token": "JWT_TOKEN",
  "user": {
    "id": "user_id",
    "email": "user@example.com",
    "full_name": "User Name",
    "role": "USER",
    "status": "active"
  }
}
```

### 5.2 Product APIs
| Method | Endpoint | Mô tả |
|--------|----------|-------|
| `GET` | `/products` | Lấy danh sách sản phẩm |
| `GET` | `/products/:id` | Lấy chi tiết sản phẩm |
| `POST` | `/products` | Tạo sản phẩm mới |
| `PUT` | `/products/:id` | Cập nhật sản phẩm |
| `DELETE` | `/products/:id` | Xóa sản phẩm |

**Create Product Request:**
```json
{
  "store_id": "store_id",
  "title": "Product Name",
  "description": "Description",
  "category_id": "category_id",
  "price": 100000,
  "discount_percentage": 10,
  "stock_quantity": 50,
  "image_urls": ["url1", "url2"],
  "status": "active"
}
```

### 5.3 Cart APIs
| Method | Endpoint | Mô tả |
|--------|----------|-------|
| `GET` | `/cart` | Lấy giỏ hàng |
| `POST` | `/cart/items` | Thêm sản phẩm vào giỏ |
| `PUT` | `/cart/items/:id` | Cập nhật số lượng |
| `DELETE` | `/cart/items/:id` | Xóa sản phẩm khỏi giỏ |
| `DELETE` | `/cart` | Xóa toàn bộ giỏ |

---

## 6. Hướng dẫn cài đặt Appium

### 6.1 Yêu cầu hệ thống
- Java JDK 11+
- Node.js 16+
- Android SDK (cho Android)
- Xcode (cho iOS - chỉ macOS)
- Appium Server 2.x
- Appium Inspector

### 6.2 Cài đặt Appium
```bash
# Cài đặt Appium Server
npm install -g appium

# Cài đặt drivers
appium driver install uiautomator2  # Android
appium driver install xcuitest      # iOS

# Kiểm tra cài đặt
appium driver list --installed
```

### 6.3 Desired Capabilities

#### Android
```java
DesiredCapabilities caps = new DesiredCapabilities();
caps.setCapability("platformName", "Android");
caps.setCapability("platformVersion", "13");
caps.setCapability("deviceName", "Android Emulator");
caps.setCapability("automationName", "UiAutomator2");
caps.setCapability("app", "/path/to/app-debug.apk");
caps.setCapability("appPackage", "com.example.ecom_frontend");
caps.setCapability("appActivity", ".MainActivity");
caps.setCapability("noReset", false);
```

#### iOS
```java
DesiredCapabilities caps = new DesiredCapabilities();
caps.setCapability("platformName", "iOS");
caps.setCapability("platformVersion", "17.0");
caps.setCapability("deviceName", "iPhone 15 Pro");
caps.setCapability("automationName", "XCUITest");
caps.setCapability("app", "/path/to/Runner.app");
caps.setCapability("bundleId", "com.example.ecomFrontend");
caps.setCapability("noReset", false);
```

---

## 7. Cấu trúc Project Java Appium

```
appium-ecommerce-test/
├── pom.xml
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/ecommerce/
│   │           ├── config/
│   │           │   ├── AppiumConfig.java
│   │           │   └── TestConfig.java
│   │           ├── pages/
│   │           │   ├── BasePage.java
│   │           │   ├── LoginPage.java
│   │           │   ├── HomePage.java
│   │           │   ├── ProductPage.java
│   │           │   ├── CartPage.java
│   │           │   └── SellerProductPage.java
│   │           ├── utils/
│   │           │   ├── DriverManager.java
│   │           │   ├── WaitUtils.java
│   │           │   └── TestDataUtils.java
│   │           └── data/
│   │               └── TestData.java
│   └── test/
│       └── java/
│           └── com/ecommerce/tests/
│               ├── BaseTest.java
│               ├── LoginTest.java
│               ├── ProductCRUDTest.java
│               └── CartTest.java
├── testng.xml
└── test-data/
    └── testdata.json
```

---

## 8. Sample Code Java

### 8.1 pom.xml
```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
         http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>com.ecommerce</groupId>
    <artifactId>appium-ecommerce-test</artifactId>
    <version>1.0-SNAPSHOT</version>

    <properties>
        <maven.compiler.source>11</maven.compiler.source>
        <maven.compiler.target>11</maven.compiler.target>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <!-- Appium Java Client -->
        <dependency>
            <groupId>io.appium</groupId>
            <artifactId>java-client</artifactId>
            <version>9.0.0</version>
        </dependency>

        <!-- TestNG -->
        <dependency>
            <groupId>org.testng</groupId>
            <artifactId>testng</artifactId>
            <version>7.8.0</version>
        </dependency>

        <!-- Selenium -->
        <dependency>
            <groupId>org.seleniumhq.selenium</groupId>
            <artifactId>selenium-java</artifactId>
            <version>4.15.0</version>
        </dependency>

        <!-- ExtentReports -->
        <dependency>
            <groupId>com.aventstack</groupId>
            <artifactId>extentreports</artifactId>
            <version>5.1.1</version>
        </dependency>

        <!-- JSON -->
        <dependency>
            <groupId>com.google.code.gson</groupId>
            <artifactId>gson</artifactId>
            <version>2.10.1</version>
        </dependency>
    </dependencies>
</project>
```

### 8.2 BasePage.java
```java
package com.ecommerce.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BasePage {
    protected AppiumDriver driver;
    protected WebDriverWait wait;

    public BasePage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    protected void waitForElement(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    protected void click(WebElement element) {
        waitForElement(element);
        element.click();
    }

    protected void sendKeys(WebElement element, String text) {
        waitForElement(element);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(WebElement element) {
        waitForElement(element);
        return element.getText();
    }

    protected boolean isDisplayed(WebElement element) {
        try {
            waitForElement(element);
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
```

### 8.3 LoginPage.java
```java
package com.ecommerce.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage {

    @AndroidFindBy(accessibility = "email_input")
    @iOSXCUITFindBy(accessibility = "email_input")
    private WebElement emailInput;

    @AndroidFindBy(accessibility = "password_input")
    @iOSXCUITFindBy(accessibility = "password_input")
    private WebElement passwordInput;

    @AndroidFindBy(accessibility = "login_button")
    @iOSXCUITFindBy(accessibility = "login_button")
    private WebElement loginButton;

    @AndroidFindBy(accessibility = "register_link")
    @iOSXCUITFindBy(accessibility = "register_link")
    private WebElement registerLink;

    @AndroidFindBy(accessibility = "error_message")
    @iOSXCUITFindBy(accessibility = "error_message")
    private WebElement errorMessage;

    public LoginPage(AppiumDriver driver) {
        super(driver);
    }

    public void enterEmail(String email) {
        sendKeys(emailInput, email);
    }

    public void enterPassword(String password) {
        sendKeys(passwordInput, password);
    }

    public void clickLoginButton() {
        click(loginButton);
    }

    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLoginButton();
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isErrorMessageDisplayed() {
        return isDisplayed(errorMessage);
    }

    public void clickRegisterLink() {
        click(registerLink);
    }

    public boolean isLoginPageDisplayed() {
        return isDisplayed(emailInput) && isDisplayed(passwordInput);
    }
}
```

### 8.4 SellerProductPage.java (CRUD Operations)
```java
package com.ecommerce.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import java.util.List;

public class SellerProductPage extends BasePage {

    // Product List Elements
    @AndroidFindBy(accessibility = "add_product_button")
    @iOSXCUITFindBy(accessibility = "add_product_button")
    private WebElement addProductButton;

    @AndroidFindBy(accessibility = "product_list")
    @iOSXCUITFindBy(accessibility = "product_list")
    private WebElement productList;

    // Add/Edit Product Form Elements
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

    @AndroidFindBy(accessibility = "save_product_button")
    @iOSXCUITFindBy(accessibility = "save_product_button")
    private WebElement saveButton;

    @AndroidFindBy(accessibility = "cancel_button")
    @iOSXCUITFindBy(accessibility = "cancel_button")
    private WebElement cancelButton;

    @AndroidFindBy(accessibility = "delete_confirm_button")
    @iOSXCUITFindBy(accessibility = "delete_confirm_button")
    private WebElement deleteConfirmButton;

    @AndroidFindBy(accessibility = "success_message")
    @iOSXCUITFindBy(accessibility = "success_message")
    private WebElement successMessage;

    public SellerProductPage(AppiumDriver driver) {
        super(driver);
    }

    // CREATE - Add new product
    public void clickAddProduct() {
        click(addProductButton);
    }

    public void fillProductForm(String title, String description, 
                                String price, String stock, String discount) {
        sendKeys(titleInput, title);
        sendKeys(descriptionInput, description);
        sendKeys(priceInput, price);
        sendKeys(stockInput, stock);
        sendKeys(discountInput, discount);
    }

    public void createProduct(String title, String description, 
                              String price, String stock, String discount) {
        clickAddProduct();
        fillProductForm(title, description, price, stock, discount);
        click(saveButton);
    }

    // READ - Get product details
    public boolean isProductListDisplayed() {
        return isDisplayed(productList);
    }

    // UPDATE - Edit product
    public void clickEditProduct(String productId) {
        WebElement editButton = driver.findElementByAccessibilityId("edit_product_" + productId);
        click(editButton);
    }

    public void updateProduct(String productId, String newTitle, String newPrice) {
        clickEditProduct(productId);
        sendKeys(titleInput, newTitle);
        sendKeys(priceInput, newPrice);
        click(saveButton);
    }

    // DELETE - Remove product
    public void clickDeleteProduct(String productId) {
        WebElement deleteButton = driver.findElementByAccessibilityId("delete_product_" + productId);
        click(deleteButton);
    }

    public void deleteProduct(String productId) {
        clickDeleteProduct(productId);
        click(deleteConfirmButton);
    }

    public void cancelDelete() {
        click(cancelButton);
    }

    // Verification methods
    public boolean isSuccessMessageDisplayed() {
        return isDisplayed(successMessage);
    }

    public String getSuccessMessage() {
        return getText(successMessage);
    }
}
```

### 8.5 CartPage.java
```java
package com.ecommerce.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

public class CartPage extends BasePage {

    @AndroidFindBy(accessibility = "cart_item_list")
    @iOSXCUITFindBy(accessibility = "cart_item_list")
    private WebElement cartItemList;

    @AndroidFindBy(accessibility = "total_price")
    @iOSXCUITFindBy(accessibility = "total_price")
    private WebElement totalPrice;

    @AndroidFindBy(accessibility = "checkout_button")
    @iOSXCUITFindBy(accessibility = "checkout_button")
    private WebElement checkoutButton;

    @AndroidFindBy(accessibility = "empty_cart_message")
    @iOSXCUITFindBy(accessibility = "empty_cart_message")
    private WebElement emptyCartMessage;

    public CartPage(AppiumDriver driver) {
        super(driver);
    }

    // Add item to cart (from product detail)
    public void addToCart(String productId) {
        WebElement addButton = driver.findElementByAccessibilityId("add_to_cart_" + productId);
        click(addButton);
    }

    // Increase quantity
    public void increaseQuantity(String itemId) {
        WebElement increaseBtn = driver.findElementByAccessibilityId("increase_qty_" + itemId);
        click(increaseBtn);
    }

    // Decrease quantity
    public void decreaseQuantity(String itemId) {
        WebElement decreaseBtn = driver.findElementByAccessibilityId("decrease_qty_" + itemId);
        click(decreaseBtn);
    }

    // Remove item
    public void removeItem(String itemId) {
        WebElement removeBtn = driver.findElementByAccessibilityId("remove_item_" + itemId);
        click(removeBtn);
    }

    // Get total price
    public String getTotalPrice() {
        return getText(totalPrice);
    }

    // Get item quantity
    public String getItemQuantity(String itemId) {
        WebElement qtyElement = driver.findElementByAccessibilityId("item_qty_" + itemId);
        return getText(qtyElement);
    }

    // Check if cart is empty
    public boolean isCartEmpty() {
        return isDisplayed(emptyCartMessage);
    }

    // Proceed to checkout
    public void clickCheckout() {
        click(checkoutButton);
    }
}
```

### 8.6 BaseTest.java
```java
package com.ecommerce.tests;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.*;
import java.net.URL;
import java.time.Duration;

public class BaseTest {
    protected AppiumDriver driver;
    protected String platform;

    @Parameters({"platform"})
    @BeforeMethod
    public void setUp(@Optional("android") String platform) throws Exception {
        this.platform = platform;
        DesiredCapabilities caps = new DesiredCapabilities();

        if (platform.equalsIgnoreCase("android")) {
            caps.setCapability("platformName", "Android");
            caps.setCapability("platformVersion", "13");
            caps.setCapability("deviceName", "Android Emulator");
            caps.setCapability("automationName", "UiAutomator2");
            caps.setCapability("app", System.getProperty("user.dir") + "/apps/app-debug.apk");
            caps.setCapability("appPackage", "com.example.ecom_frontend");
            caps.setCapability("appActivity", ".MainActivity");
            caps.setCapability("noReset", false);
            
            driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), caps);
        } else if (platform.equalsIgnoreCase("ios")) {
            caps.setCapability("platformName", "iOS");
            caps.setCapability("platformVersion", "17.0");
            caps.setCapability("deviceName", "iPhone 15 Pro");
            caps.setCapability("automationName", "XCUITest");
            caps.setCapability("app", System.getProperty("user.dir") + "/apps/Runner.app");
            caps.setCapability("bundleId", "com.example.ecomFrontend");
            caps.setCapability("noReset", false);
            
            driver = new IOSDriver(new URL("http://127.0.0.1:4723"), caps);
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
```

### 8.7 LoginTest.java
```java
package com.ecommerce.tests;

import com.ecommerce.pages.LoginPage;
import com.ecommerce.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(priority = 1, description = "TC_LOGIN_001: Login với thông tin hợp lệ")
    public void testLoginSuccess() {
        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = new HomePage(driver);

        loginPage.login("user@test.com", "password123");

        Assert.assertTrue(homePage.isHomePageDisplayed(), 
            "Home page should be displayed after successful login");
    }

    @Test(priority = 2, description = "TC_LOGIN_002: Login với email sai")
    public void testLoginWithWrongEmail() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("wrong@email.com", "password123");

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
            "Error message should be displayed");
        Assert.assertTrue(loginPage.getErrorMessage().contains("không đúng"), 
            "Error message should indicate invalid credentials");
    }

    @Test(priority = 3, description = "TC_LOGIN_003: Login với password sai")
    public void testLoginWithWrongPassword() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("user@test.com", "wrongpassword");

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
            "Error message should be displayed");
    }

    @Test(priority = 4, description = "TC_LOGIN_004: Login với email rỗng")
    public void testLoginWithEmptyEmail() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("", "password123");

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
            "Validation error should be displayed for empty email");
    }

    @Test(priority = 5, description = "TC_LOGIN_005: Login với password rỗng")
    public void testLoginWithEmptyPassword() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("user@test.com", "");

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
            "Validation error should be displayed for empty password");
    }

    @Test(priority = 6, description = "TC_LOGIN_006: Login với email format sai")
    public void testLoginWithInvalidEmailFormat() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("invalid-email", "password123");

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
            "Validation error should be displayed for invalid email format");
    }
}
```

### 8.8 ProductCRUDTest.java
```java
package com.ecommerce.tests;

import com.ecommerce.pages.LoginPage;
import com.ecommerce.pages.SellerProductPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductCRUDTest extends BaseTest {
    
    private SellerProductPage productPage;
    private static final String SELLER_EMAIL = "seller@test.com";
    private static final String SELLER_PASSWORD = "password123";

    @BeforeMethod
    public void loginAsSeller() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(SELLER_EMAIL, SELLER_PASSWORD);
        productPage = new SellerProductPage(driver);
    }

    // CREATE Tests
    @Test(priority = 1, description = "TC_PRODUCT_001: Thêm sản phẩm thành công")
    public void testCreateProductSuccess() {
        productPage.createProduct(
            "Test Product",
            "This is a test product description",
            "100000",
            "50",
            "10"
        );

        Assert.assertTrue(productPage.isSuccessMessageDisplayed(),
            "Success message should be displayed");
        Assert.assertTrue(productPage.getSuccessMessage().contains("thành công"),
            "Success message should indicate product created");
    }

    @Test(priority = 2, description = "TC_PRODUCT_002: Thêm sản phẩm thiếu title")
    public void testCreateProductWithoutTitle() {
        productPage.clickAddProduct();
        productPage.fillProductForm("", "Description", "100000", "50", "0");
        
        // Save button should be disabled or show validation error
        Assert.assertTrue(productPage.isErrorMessageDisplayed(),
            "Validation error should be displayed for missing title");
    }

    @Test(priority = 3, description = "TC_PRODUCT_003: Thêm sản phẩm với giá âm")
    public void testCreateProductWithNegativePrice() {
        productPage.clickAddProduct();
        productPage.fillProductForm("Test Product", "Description", "-100", "50", "0");
        
        Assert.assertTrue(productPage.isErrorMessageDisplayed(),
            "Validation error should be displayed for negative price");
    }

    // UPDATE Tests
    @Test(priority = 4, description = "TC_PRODUCT_005: Sửa title sản phẩm")
    public void testUpdateProductTitle() {
        String productId = "existing_product_id";  // Get from test data
        String newTitle = "Updated Product Title";

        productPage.updateProduct(productId, newTitle, "");

        Assert.assertTrue(productPage.isSuccessMessageDisplayed(),
            "Success message should be displayed after update");
    }

    @Test(priority = 5, description = "TC_PRODUCT_006: Sửa giá sản phẩm")
    public void testUpdateProductPrice() {
        String productId = "existing_product_id";
        String newPrice = "150000";

        productPage.updateProduct(productId, "", newPrice);

        Assert.assertTrue(productPage.isSuccessMessageDisplayed(),
            "Success message should be displayed after price update");
    }

    // DELETE Tests
    @Test(priority = 6, description = "TC_PRODUCT_008: Xóa sản phẩm thành công")
    public void testDeleteProductSuccess() {
        String productId = "product_to_delete";

        productPage.deleteProduct(productId);

        Assert.assertTrue(productPage.isSuccessMessageDisplayed(),
            "Success message should be displayed after deletion");
    }

    @Test(priority = 7, description = "TC_PRODUCT_009: Hủy xóa sản phẩm")
    public void testCancelDeleteProduct() {
        String productId = "existing_product_id";

        productPage.clickDeleteProduct(productId);
        productPage.cancelDelete();

        Assert.assertTrue(productPage.isProductListDisplayed(),
            "Product list should still be displayed");
    }
}
```

### 8.9 CartTest.java
```java
package com.ecommerce.tests;

import com.ecommerce.pages.LoginPage;
import com.ecommerce.pages.CartPage;
import com.ecommerce.pages.ProductDetailPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {
    
    private CartPage cartPage;
    private static final String USER_EMAIL = "user@test.com";
    private static final String USER_PASSWORD = "password123";

    @BeforeMethod
    public void loginAsUser() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(USER_EMAIL, USER_PASSWORD);
        cartPage = new CartPage(driver);
    }

    @Test(priority = 1, description = "TC_CART_001: Thêm sản phẩm vào giỏ")
    public void testAddProductToCart() {
        String productId = "test_product_id";
        
        cartPage.addToCart(productId);
        
        Assert.assertFalse(cartPage.isCartEmpty(),
            "Cart should not be empty after adding product");
    }

    @Test(priority = 2, description = "TC_CART_002: Tăng số lượng sản phẩm")
    public void testIncreaseQuantity() {
        String itemId = "cart_item_id";
        String initialQty = cartPage.getItemQuantity(itemId);
        
        cartPage.increaseQuantity(itemId);
        
        String newQty = cartPage.getItemQuantity(itemId);
        Assert.assertEquals(Integer.parseInt(newQty), 
            Integer.parseInt(initialQty) + 1,
            "Quantity should increase by 1");
    }

    @Test(priority = 3, description = "TC_CART_003: Giảm số lượng sản phẩm")
    public void testDecreaseQuantity() {
        String itemId = "cart_item_id";
        // First ensure quantity is > 1
        cartPage.increaseQuantity(itemId);
        String initialQty = cartPage.getItemQuantity(itemId);
        
        cartPage.decreaseQuantity(itemId);
        
        String newQty = cartPage.getItemQuantity(itemId);
        Assert.assertEquals(Integer.parseInt(newQty), 
            Integer.parseInt(initialQty) - 1,
            "Quantity should decrease by 1");
    }

    @Test(priority = 4, description = "TC_CART_004: Xóa sản phẩm khỏi giỏ")
    public void testRemoveItemFromCart() {
        String itemId = "cart_item_id";
        
        cartPage.removeItem(itemId);
        
        // Verify item is removed (cart might be empty or item not found)
        Assert.assertTrue(cartPage.isCartEmpty() || 
            !isItemInCart(itemId),
            "Item should be removed from cart");
    }

    private boolean isItemInCart(String itemId) {
        try {
            driver.findElementByAccessibilityId("item_qty_" + itemId);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
```

### 8.10 testng.xml
```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE suite SYSTEM "https://testng.org/testng-1.0.dtd">
<suite name="Ecommerce App Test Suite" parallel="false">
    
    <!-- Android Tests -->
    <test name="Android Tests">
        <parameter name="platform" value="android"/>
        <classes>
            <class name="com.ecommerce.tests.LoginTest"/>
            <class name="com.ecommerce.tests.ProductCRUDTest"/>
            <class name="com.ecommerce.tests.CartTest"/>
        </classes>
    </test>
    
    <!-- iOS Tests -->
    <test name="iOS Tests">
        <parameter name="platform" value="ios"/>
        <classes>
            <class name="com.ecommerce.tests.LoginTest"/>
            <class name="com.ecommerce.tests.ProductCRUDTest"/>
            <class name="com.ecommerce.tests.CartTest"/>
        </classes>
    </test>
    
</suite>
```

---

## 9. Prompts gợi ý cho AI

### 9.1 Prompt tạo Test Script Login
```
Tạo Appium automation test script bằng Java cho chức năng đăng nhập ứng dụng Flutter Ecommerce với các yêu cầu:

1. Platform: Android và iOS
2. Test cases cần cover:
   - Login thành công với email/password hợp lệ
   - Login thất bại với email sai
   - Login thất bại với password sai
   - Validation email rỗng
   - Validation password rỗng
   - Validation email format sai

3. Sử dụng:
   - Page Object Model pattern
   - TestNG framework
   - Appium Java Client 9.x
   - Cross-platform locators (AndroidFindBy, iOSXCUITFindBy)

4. API endpoint: POST /auth/login
   Request: { "email": "string", "password": "string" }
   Response: { "access_token": "JWT", "user": {...} }

5. Desired Capabilities đã có sẵn
```

### 9.2 Prompt tạo Test Script CRUD Product
```
Tạo Appium automation test script bằng Java cho chức năng quản lý sản phẩm (CRUD) của Seller trong ứng dụng Flutter Ecommerce:

1. Chức năng cần test:
   - CREATE: Thêm sản phẩm mới với đầy đủ thông tin (title, description, price, stock, discount, category, images)
   - READ: Xem danh sách sản phẩm, chi tiết sản phẩm
   - UPDATE: Sửa thông tin sản phẩm (title, price, stock, status)
   - DELETE: Xóa sản phẩm với confirm dialog

2. Validation cần test:
   - Title: required, 2-200 ký tự
   - Price: required, >= 0
   - Discount: 0-100%
   - Stock: >= 0

3. API endpoints:
   - POST /products (create)
   - GET /products/:id (read)
   - PUT /products/:id (update)
   - DELETE /products/:id (delete)

4. Yêu cầu kỹ thuật:
   - Page Object Model
   - TestNG với @DataProvider cho data-driven testing
   - Assertions rõ ràng cho từng test case
   - Screenshot khi test fail
```

### 9.3 Prompt tạo Test Script Cart
```
Tạo Appium automation test script bằng Java cho chức năng giỏ hàng trong ứng dụng Flutter Ecommerce:

1. Chức năng cần test:
   - Thêm sản phẩm vào giỏ từ trang chi tiết
   - Tăng số lượng sản phẩm trong giỏ
   - Giảm số lượng sản phẩm trong giỏ
   - Xóa sản phẩm khỏi giỏ
   - Tính toán tổng tiền khi thay đổi số lượng
   - Áp dụng mã giảm giá
   - Xóa toàn bộ giỏ hàng

2. API endpoints:
   - GET /cart (lấy giỏ hàng)
   - POST /cart/items (thêm sản phẩm)
   - PUT /cart/items/:id (cập nhật số lượng)
   - DELETE /cart/items/:id (xóa sản phẩm)
   - DELETE /cart (xóa toàn bộ)

3. Yêu cầu:
   - Verify số lượng thay đổi đúng
   - Verify tổng tiền tính đúng
   - Handle trường hợp giỏ hàng rỗng
   - Cross-platform (Android/iOS)
```

### 9.4 Prompt tổng hợp Full Test Suite
```
Tạo complete Appium automation test project bằng Java cho ứng dụng Flutter Ecommerce mobile app với các yêu cầu:

1. Project structure:
   - Maven project với pom.xml
   - Page Object Model pattern
   - TestNG framework
   - ExtentReports cho báo cáo
   - Cross-platform support (Android/iOS)

2. Modules cần test:
   a) Authentication: Login, Register, Forgot Password
   b) Product Management (Seller): CRUD operations
   c) Cart: Add, Update, Remove items
   d) Order: Checkout flow

3. Test data:
   - JSON file cho test data
   - Data-driven testing với @DataProvider

4. Utilities:
   - DriverManager cho quản lý driver
   - WaitUtils cho explicit waits
   - ScreenshotUtils cho capture evidence
   - TestListener cho hooks

5. CI/CD ready:
   - testng.xml cho parallel execution
   - Maven Surefire plugin configuration
   - JUnit-style reports
```

---

## 📝 Ghi chú quan trọng

### Accessibility IDs trong Flutter
Để Appium có thể locate được elements, cần thêm `Semantics` widget với `identifier` trong Flutter code:

```dart
Semantics(
  identifier: 'email_input',  // Accessibility ID
  child: TextField(
    controller: emailController,
    decoration: InputDecoration(labelText: 'Email'),
  ),
)
```

Hoặc sử dụng `Key`:
```dart
TextField(
  key: Key('email_input'),
  controller: emailController,
)
```

### Build APK/IPA cho testing
```bash
# Android
flutter build apk --debug

# iOS (chỉ trên macOS)
flutter build ios --debug
```

### Chạy Appium Server
```bash
appium --port 4723 --base-path /wd/hub
```

### Chạy Tests
```bash
# Chạy tất cả tests
mvn clean test

# Chạy test cụ thể
mvn test -Dtest=LoginTest

# Chạy với platform cụ thể
mvn test -Dplatform=android
```

---

## 📚 Tài liệu tham khảo
- [Appium Documentation](https://appium.io/docs/en/2.0/)
- [Appium Java Client](https://github.com/appium/java-client)
- [TestNG Documentation](https://testng.org/doc/)
- [Flutter Testing with Appium](https://flutter.dev/docs/testing)
