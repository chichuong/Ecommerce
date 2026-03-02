# Appium Ecommerce Test - Project README

## 📱 Appium Automation Testing for Ecommerce Mobile App

Đây là project automation testing sử dụng Appium để test ứng dụng Ecommerce mobile (Flutter).

### 🏗️ Cấu trúc Project

```
appium-ecommerce-test/
├── pom.xml                                    # Maven dependencies
├── testng.xml                                 # TestNG suite configuration
├── testng-android.xml                         # Android-only test suite
├── testng-ios.xml                             # iOS-only test suite
├── src/
│   ├── main/java/com/ecommerce/
│   │   ├── config/
│   │   │   ├── AppiumConfig.java              # Appium driver configuration
│   │   │   ├── DriverManager.java             # Thread-safe driver management
│   │   │   └── TestConfig.java                # Test configuration loader
│   │   ├── pages/
│   │   │   ├── BasePage.java                  # Base page with common methods
│   │   │   ├── LoginPage.java                 # Login screen page object
│   │   │   ├── HomePage.java                  # Home screen page object
│   │   │   ├── SellerProductPage.java         # Seller product CRUD page object
│   │   │   ├── CartPage.java                  # Shopping cart page object
│   │   │   └── RegisterPage.java              # Registration page object
│   │   ├── utils/
│   │   │   ├── ScreenshotUtils.java           # Screenshot capture utility
│   │   │   ├── WaitUtils.java                 # Explicit wait utility
│   │   │   └── TestDataUtils.java             # Test data management utility
│   │   └── listeners/
│   │       ├── TestListener.java              # TestNG test listener
│   │       └── ExtentReportListener.java      # ExtentReports listener
│   └── test/
│       ├── java/com/ecommerce/tests/
│       │   ├── BaseTest.java                  # Base test class
│       │   ├── LoginTest.java                 # Login test cases
│       │   ├── ProductCRUDTest.java           # Product CRUD test cases
│       │   └── CartTest.java                  # Cart test cases
│       └── resources/
│           ├── config.properties              # Test configuration
│           └── testdata/
│               ├── login_data.json            # Login test data
│               ├── product_data.json          # Product test data
│               └── cart_data.json             # Cart test data
└── apps/                                      # APK/IPA files (không commit)
    ├── app-debug.apk
    └── Runner.app
```

### 📋 Prerequisites

1. **Java JDK 11+**
   ```bash
   java -version
   ```

2. **Maven 3.6+**
   ```bash
   mvn -version
   ```

3. **Node.js 16+** (for Appium)
   ```bash
   node -v
   ```

4. **Appium Server 2.x**
   ```bash
   npm install -g appium
   appium driver install uiautomator2
   appium driver install xcuitest
   ```

5. **Android SDK** (for Android testing)
   - Set ANDROID_HOME environment variable
   - Install platform-tools and build-tools

6. **Xcode** (for iOS testing - macOS only)

### 🚀 Cài đặt và Chạy Tests

#### 1. Clone và Setup

```bash
# Di chuyển vào thư mục project
cd appium-ecommerce-test

# Cài đặt dependencies
mvn clean install -DskipTests
```

#### 2. Build APK từ Flutter App

```bash
cd ../ecom_frontend
flutter build apk --debug
# Copy APK vào thư mục apps/
cp build/app/outputs/flutter-apk/app-debug.apk ../appium-ecommerce-test/apps/
```

#### 3. Khởi động Appium Server

```bash
appium --port 4723
```

#### 4. Chạy Tests

```bash
# Chạy tất cả tests (Android)
mvn test -Dplatform=android

# Chạy tất cả tests (iOS)
mvn test -Dplatform=ios

# Chạy test suite cụ thể
mvn test -DsuiteXmlFile=testng-android.xml

# Chạy test class cụ thể
mvn test -Dtest=LoginTest

# Chạy test method cụ thể
mvn test -Dtest=LoginTest#testLoginWithValidCredentials
```

### 📝 Test Cases

#### Login Tests (LoginTest.java)
| TC ID | Description |
|-------|-------------|
| TC_LOGIN_001 | Login với thông tin hợp lệ |
| TC_LOGIN_002 | Login với email sai |
| TC_LOGIN_003 | Login với password sai |
| TC_LOGIN_004 | Login với email rỗng |
| TC_LOGIN_005 | Login với password rỗng |
| TC_LOGIN_006 | Login với email format sai |
| TC_LOGIN_007 | Login với cả email và password rỗng |
| TC_LOGIN_008 | Kiểm tra hiển thị/ẩn mật khẩu |
| TC_LOGIN_009 | Kiểm tra link đăng ký |
| TC_LOGIN_010 | Login với password quá ngắn |

#### Product CRUD Tests (ProductCRUDTest.java)
| TC ID | Description |
|-------|-------------|
| TC_PRODUCT_001 | Thêm sản phẩm thành công |
| TC_PRODUCT_002 | Thêm sản phẩm thiếu title |
| TC_PRODUCT_003 | Thêm sản phẩm với giá âm |
| TC_PRODUCT_004 | Thêm sản phẩm với discount > 100% |
| TC_PRODUCT_005 | Sửa title sản phẩm |
| TC_PRODUCT_006 | Sửa giá sản phẩm |
| TC_PRODUCT_007 | Sửa số lượng tồn kho |
| TC_PRODUCT_008 | Xóa sản phẩm thành công |
| TC_PRODUCT_009 | Hủy xóa sản phẩm |

#### Cart Tests (CartTest.java)
| TC ID | Description |
|-------|-------------|
| TC_CART_001 | Thêm sản phẩm vào giỏ |
| TC_CART_002 | Tăng số lượng sản phẩm |
| TC_CART_003 | Giảm số lượng sản phẩm |
| TC_CART_004 | Xóa sản phẩm khỏi giỏ |
| TC_CART_005 | Xóa toàn bộ giỏ hàng |
| TC_CART_006 | Kiểm tra tổng tiền |
| TC_CART_007 | Áp dụng mã giảm giá hợp lệ |
| TC_CART_008 | Áp dụng mã giảm giá không hợp lệ |
| TC_CART_009 | Checkout với giỏ rỗng |
| TC_CART_010 | Checkout với giỏ có sản phẩm |

### 📊 Test Reports

Sau khi chạy tests, reports sẽ được tạo tại:
- **TestNG Report**: `test-output/index.html`
- **Extent Report**: `test-output/reports/TestReport_[timestamp].html`
- **Screenshots**: `test-output/screenshots/`

### ⚙️ Configuration

Chỉnh sửa file `src/test/resources/config.properties` để thay đổi:
- Platform settings
- Appium server URL
- Timeout values
- App paths

### 🔧 Troubleshooting

1. **Appium server not running**
   ```bash
   appium --port 4723
   ```

2. **Device not found**
   - Android: Check `adb devices`
   - iOS: Check device in Xcode

3. **App not installed**
   - Verify APK/IPA path in config
   - Check app permissions

4. **Element not found**
   - Update Accessibility IDs in Flutter app
   - Use Appium Inspector to verify locators

### 📚 Resources

- [Appium Documentation](https://appium.io/docs/en/2.0/)
- [TestNG Documentation](https://testng.org/doc/)
- [Flutter Testing](https://flutter.dev/docs/testing)

---

**Author**: Ecommerce Test Team  
**Version**: 1.0.0
