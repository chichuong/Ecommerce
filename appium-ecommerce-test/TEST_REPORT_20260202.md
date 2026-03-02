# 📋 BÁO CÁO KIỂM THỬ TỰ ĐỘNG
## Ứng dụng Thương Mại Điện Tử (Ecommerce Mobile App)

---

## 📌 1. TEST OVERVIEW

| Thông tin | Chi tiết |
|-----------|----------|
| **Tên dự án** | Ứng dụng Thương Mại Điện Tử (Ecommerce Mobile App) |
| **Build Version** | 1.0-SNAPSHOT |
| **Ngày thực hiện test** | 02/01/2026 |
| **Người thực hiện** | Lý Chí Chương |
| **Phạm vi test** | Module Đăng nhập (Login) & Module Giỏ hàng (Cart) |
| **Framework** | Appium + TestNG + ExtentReports |
| **Công cụ sử dụng** | Appium Server 2.x, Java Client 8.6.0, Selenium 4.14.0, TestNG 7.8.0, Maven, Android Studio |

### Phạm vi kiểm thử chi tiết:
- ✅ **Module Login**: 9 test cases (TC_LOGIN_001 → TC_LOGIN_009)
  - Đăng nhập hợp lệ, email/password sai, validation trường trống
- ✅ **Module Cart**: 10 test cases (TC_CART_001 → TC_CART_010)
  - Thêm/xóa sản phẩm, cập nhật số lượng, mã giảm giá, checkout

---

## 🖥️ 2. TEST ENVIRONMENT

### Platform & Thiết bị

| Thông tin | Chi tiết |
|-----------|----------|
| **Platform** | Android |
| **Android Version** | 13 (API 33) |
| **Device Name** | SM G991U (Samsung Galaxy S21) - android-arm64 |
| **Automation Name** | UiAutomator2 |
| **App Package** | com.example.ecom_frontend |
| **App Activity** | .MainActivity |

### Môi trường test

| Thông tin | Chi tiết |
|-----------|----------|
| **Environment** | QA (Quality Assurance) |
| **Appium Server** | http://127.0.0.1:4723 |
| **Backend API** | http://localhost:3000/api |
| **Network Condition** | Local WiFi - Ổn định |

### Cấu hình Timeout

| Loại | Giá trị |
|------|---------|
| Implicit Wait | 10 giây |
| Explicit Wait | 30 giây |
| Page Load Timeout | 60 giây |
| API Timeout | 30,000ms |

---

## 📊 3. EXECUTION SUMMARY

### Tổng hợp kết quả

| Metric | Số lượng | Tỷ lệ |
|--------|----------|-------|
| **Tổng số Test Cases** | 19 | 100% |
| **✅ Passed** | 0 | 0% |
| **❌ Failed** | 0 | 0% |
| **⏭️ Skipped** | 19 | 100% |
| **⚠️ Others** | 0 | 0% |

### Phân chia theo Module

| Module | Passed | Failed | Skipped | Total |
|--------|--------|--------|---------|-------|
| **LoginTest** | 0 | 0 | 9 | 9 |
| **CartTest** | 0 | 0 | 10 | 10 |

### Thời gian thực thi

| Thông tin | Giá trị |
|-----------|---------|
| **Thời gian bắt đầu** | 02/02/2026 00:01:40 |
| **Thời gian kết thúc** | 02/02/2026 00:01:41 |
| **Tổng thời gian chạy** | ~1 giây |
| **Lý do thời gian ngắn** | Tất cả test bị SKIP trong @BeforeMethod/@BeforeClass |

### Biểu đồ kết quả
```
Pass Rate: ████████████████████ 0%
Skip Rate: ████████████████████ 100%

Login Tests:  [SKIP][SKIP][SKIP][SKIP][SKIP][SKIP][SKIP][SKIP][SKIP]
Cart Tests:   [SKIP][SKIP][SKIP][SKIP][SKIP][SKIP][SKIP][SKIP][SKIP][SKIP]
```

---

## 🔴 4. FAILED/SKIPPED TEST ANALYSIS (QUAN TRỌNG)

### 🔍 Nguyên nhân gốc rễ (Root Cause)

Tất cả 19 test cases đều bị **SKIP** do cùng một lỗi:

```
java.lang.IllegalArgumentException: Input must be set
    at org.openqa.selenium.internal.Require.nonNull(Require.java:60)
    at org.openqa.selenium.support.ui.FluentWait.<init>(FluentWait.java:94)
    at org.openqa.selenium.support.ui.WebDriverWait.<init>(WebDriverWait.java:74)
    at com.ecommerce.pages.BasePage.<init>(BasePage.java:28)
```

**⚠️ PHÂN TÍCH:** Lỗi xảy ra trong `BasePage` constructor tại dòng 28 khi khởi tạo `WebDriverWait`. Nguyên nhân là **driver = null** được truyền vào `WebDriverWait`.

---

### 📋 Chi tiết từng Test Case bị Skip

#### **Module Login (9 tests)**

| # | Test Case | Mô tả chức năng | Expected Result | Actual Result | Nguyên nhân | Mức độ |
|---|-----------|-----------------|-----------------|---------------|-------------|--------|
| 1 | `testLoginWithValidCredentials` | Đăng nhập với email và password đúng | Chuyển đến trang Home, hiển thị "Xin chào" | SKIPPED - Driver null | 🔧 Lỗi Automation Script | **Critical** |
| 2 | `testLoginWithWrongEmail` | Đăng nhập với email không tồn tại | Hiển thị thông báo lỗi, ở lại trang Login | SKIPPED - Driver null | 🔧 Lỗi Automation Script | **High** |
| 3 | `testLoginWithWrongPassword` | Đăng nhập với password sai | Hiển thị thông báo lỗi, ở lại trang Login | SKIPPED - Driver null | 🔧 Lỗi Automation Script | **High** |
| 4 | `testLoginWithEmptyEmail` | Đăng nhập khi email trống | Hiển thị validation error | SKIPPED - Driver null | 🔧 Lỗi Automation Script | **Medium** |
| 5 | `testLoginWithEmptyPassword` | Đăng nhập khi password trống | Hiển thị validation error | SKIPPED - Driver null | 🔧 Lỗi Automation Script | **Medium** |
| 6 | `testLoginWithInvalidEmailFormat` | Đăng nhập với email sai định dạng | Hiển thị validation error | SKIPPED - Driver null | 🔧 Lỗi Automation Script | **Medium** |
| 7 | `testLoginWithBothFieldsEmpty` | Đăng nhập khi cả 2 trường trống | Hiển thị validation error | SKIPPED - Driver null | 🔧 Lỗi Automation Script | **Medium** |
| 8 | `testPasswordVisibilityToggle` | Kiểm tra nút hiện/ẩn password | Password toggle hoạt động | SKIPPED - Driver null | 🔧 Lỗi Automation Script | **Low** |
| 9 | `testNavigateToRegister` | Chuyển sang trang đăng ký | Chuyển đến màn hình Register | SKIPPED - Driver null | 🔧 Lỗi Automation Script | **Low** |

#### **Module Cart (10 tests)**

| # | Test Case | Mô tả chức năng | Expected Result | Actual Result | Nguyên nhân | Mức độ |
|---|-----------|-----------------|-----------------|---------------|-------------|--------|
| 1 | `testAddProductToCart` | Thêm sản phẩm vào giỏ hàng | Sản phẩm xuất hiện trong giỏ | SKIPPED - Driver null | 🔧 Lỗi Automation Script | **Critical** |
| 2 | `testIncreaseProductQuantity` | Tăng số lượng sản phẩm | Số lượng +1, tổng tiền cập nhật | SKIPPED - Driver null | 🔧 Lỗi Automation Script | **High** |
| 3 | `testDecreaseProductQuantity` | Giảm số lượng sản phẩm | Số lượng -1, tổng tiền cập nhật | SKIPPED - Driver null | 🔧 Lỗi Automation Script | **High** |
| 4 | `testRemoveItemFromCart` | Xóa sản phẩm khỏi giỏ | Sản phẩm biến mất, hiện "Đã xóa" | SKIPPED - Driver null | 🔧 Lỗi Automation Script | **High** |
| 5 | `testClearCart` | Xóa toàn bộ giỏ hàng | Giỏ hàng trống | SKIPPED - Driver null | 🔧 Lỗi Automation Script | **High** |
| 6 | `testCartTotalCalculation` | Kiểm tra tính tổng tiền | Tổng tiền = Σ(giá × số lượng) | SKIPPED - Driver null | 🔧 Lỗi Automation Script | **High** |
| 7 | `testApplyValidDiscountCode` | Áp dụng mã giảm giá hợp lệ | Hiển thị số tiền được giảm | SKIPPED - Driver null | 🔧 Lỗi Automation Script | **Medium** |
| 8 | `testApplyInvalidDiscountCode` | Áp dụng mã giảm giá không hợp lệ | Hiển thị thông báo mã không hợp lệ | SKIPPED - Driver null | 🔧 Lỗi Automation Script | **Medium** |
| 9 | `testCheckoutWithEmptyCart` | Checkout khi giỏ hàng trống | Không cho phép checkout | SKIPPED - Driver null | 🔧 Lỗi Automation Script | **Medium** |
| 10 | `testCheckoutWithItems` | Checkout thành công | Chuyển đến trang thanh toán | SKIPPED - Driver null | 🔧 Lỗi Automation Script | **Critical** |

---

## 🐛 5. DEFECT SUMMARY

### Tổng hợp nhóm lỗi

| Loại lỗi | Số lượng | Tỷ lệ | Chi tiết |
|----------|----------|-------|----------|
| **🔧 Automation Script Issues** | 19 | 100% | Driver không được khởi tạo đúng cách |
| **🖥️ UI Issues** | 0 | 0% | Không phát hiện (chưa thể test) |
| **⚙️ Functional Issues** | 0 | 0% | Không phát hiện (chưa thể test) |
| **⏱️ Performance/Timeout** | 0 | 0% | Không phát hiện |
| **🌐 Network Issues** | 0 | 0% | Không phát hiện |

### Defect Report

| Defect ID | Loại | Mô tả | Ảnh hưởng | Mức độ | Trạng thái |
|-----------|------|-------|-----------|--------|------------|
| **DEF-001** | Automation Script | `WebDriverWait` nhận `null` driver trong `BasePage.java:28` | Toàn bộ test suite không chạy được | **Blocker** | 🔴 Open |
| **DEF-002** | Automation Script | Driver không được khởi tạo trước `@BeforeMethod`/`@BeforeClass` | Test setup fails | **Blocker** | 🔴 Open |

### Chi tiết kỹ thuật DEF-001

```java
// Vấn đề tại BasePage.java dòng 28:
public BasePage(AppiumDriver driver) {
    this.driver = driver;
    // LỖI: driver = null tại thời điểm này
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    // WebDriverWait.constructor yêu cầu driver != null
}
```

**Nguyên nhân có thể:**
1. ❌ `BaseTest.setupDriver()` không được gọi trước `initPages()`
2. ❌ Appium server chưa khởi động hoặc không kết nối được
3. ❌ Thiếu hoặc sai cấu hình trong `config.properties`
4. ❌ Device/Emulator chưa được kết nối

---

## 🔬 6. STABILITY ASSESSMENT

### Đánh giá độ ổn định của Automation Suite

| Tiêu chí | Đánh giá | Ghi chú |
|----------|----------|---------|
| **Flaky Tests** | ⚠️ Không xác định | Không thể đánh giá vì tất cả test bị skip |
| **Driver Initialization** | ❌ Không ổn định | Driver = null, setup thất bại |
| **Wait Strategy** | ⚠️ Chưa được kiểm chứng | WebDriverWait được config nhưng chưa test được |
| **Locator Stability** | ⚠️ Chưa được kiểm chứng | Các locator chưa được validate |
| **Test Data Management** | ⚠️ Chưa được kiểm chứng | Test data có trong CSV nhưng chưa sử dụng |

### Phân tích chi tiết

#### ✅ Điểm mạnh:
- Test case design document đầy đủ (19 test cases)
- Framework structure tốt (Page Object Model)
- ExtentReports được cấu hình cho báo cáo HTML
- Config properties được tổ chức hợp lý

#### ❌ Điểm cần cải thiện:
1. **Driver Setup Failure**: Cần kiểm tra lại luồng khởi tạo driver
2. **No Screenshot on Skip**: Không có screenshot khi test bị skip
3. **No Pre-condition Check**: Thiếu validation Appium server status trước khi chạy test
4. **Missing Retry Mechanism**: Retry được config nhưng không hoạt động cho setup failures

### Kết quả kiểm tra môi trường

| Component | Status | Ghi chú |
|-----------|--------|---------|
| Appium Server | ⚠️ Unknown | Cần verify 127.0.0.1:4723 |
| Android Device | ✅ Connected | SM G991U (android-arm64) hiển thị trong VS Code |
| APK File | ⚠️ Unknown | Cần kiểm tra apps/app-debug.apk |
| Backend Server | ⚠️ Unknown | localhost:3000 |

---

## 💡 7. RECOMMENDATIONS

### 🛠️ Cho Team Automation (Ưu tiên CAO)

#### Khắc phục ngay (Blocker):

1. **Fix Driver Initialization**
   ```java
   // Đảm bảo setupDriver() được gọi VÀ thành công trước khi tạo Page objects
   @BeforeClass
   public void setup() {
       driver = setupDriver(); // Phải return driver hợp lệ
       assertNotNull(driver, "Driver initialization failed!");
   }
   ```

2. **Thêm Pre-condition Checks**
   ```java
   @BeforeSuite
   public void validateEnvironment() {
       // Check Appium server
       assertTrue(isAppiumRunning(), "Appium server not running!");
       // Check device
       assertTrue(isDeviceConnected(), "No device connected!");
   }
   ```

3. **Improve Error Handling in BasePage**
   ```java
   public BasePage(AppiumDriver driver) {
       if (driver == null) {
           throw new IllegalStateException("Driver cannot be null. Check driver setup.");
       }
       this.driver = driver;
       this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
   }
   ```

#### Cải thiện (Priority Medium):

4. **Thêm Screenshot cho tất cả trạng thái** (Pass/Fail/Skip)
5. **Implement Soft Assertions** để capture nhiều failures trong 1 test
6. **Thêm Logging** chi tiết cho debugging
7. **Cải thiện Wait Strategy** - Dùng FluentWait với điều kiện cụ thể

### 👨‍💻 Cho Team Dev

1. **Không có bug ứng dụng được phát hiện** trong lần chạy này
2. ⚠️ Cần chạy lại test sau khi fix automation để verify chức năng

### 🌐 Cho Môi trường Test

1. **Verify Appium Server**
   ```bash
   # Kiểm tra Appium đang chạy
   appium --version
   # Khởi động nếu cần
   appium -p 4723
   ```

2. **Verify Device Connection**
   ```bash
   adb devices
   # Expected: SM G991U device
   ```

3. **Check APK exists**
   ```bash
   # Verify file: appium-ecommerce-test/apps/app-debug.apk
   ```

4. **Start Backend Server**
   ```bash
   cd Ecom_backend
   npm start
   # Server should run on localhost:3000
   ```

### 📅 Action Items

| # | Task | Owner | Priority | ETA |
|---|------|-------|----------|-----|
| 1 | Fix driver initialization trong BaseTest | Automation | 🔴 Blocker | Immediate |
| 2 | Thêm pre-suite validation checks | Automation | 🔴 High | 1 ngày |
| 3 | Run Appium server verification | Automation | 🔴 High | Immediate |
| 4 | Re-run full test suite sau khi fix | Automation | 🟡 Medium | Sau task 1-3 |
| 5 | Thêm screenshot cho skip tests | Automation | 🟢 Low | 3 ngày |

---

## 📎 8. ARTIFACTS

### Screenshots (Fail/Error)

Các screenshot trong thư mục `test-output/screenshots/`:

| File | Mô tả | Timestamp |
|------|-------|-----------|
| `FAILED_testLoginWithValidCredentials_20260201_232153.png` | Login fail | 01/02/2026 23:21:53 |
| `FAILED_testLoginWithValidCredentials_20260201_232445.png` | Login fail | 01/02/2026 23:24:45 |
| `FAILED_testLoginWithValidCredentials_20260201_233650.png` | Login fail | 01/02/2026 23:36:50 |
| `FAILED_testLoginWithValidCredentials_20260201_235038.png` | Login fail | 01/02/2026 23:50:38 |
| `FAILED_testLoginWithValidCredentials_20260202_193924.png` | Login fail | 02/02/2026 19:39:24 |
| `FAILED_testLoginWithValidCredentials_20260202_194600.png` | Login fail | 02/02/2026 19:46:00 |
| `FAILED_testLoginWithEmptyEmail_20260202_202438.png` | Empty email | 02/02/2026 20:24:38 |
| `FAILED_testLoginWithEmptyPassword_20260203_101442.png` | Empty password | 03/02/2026 10:14:42 |
| `FAILED_TC_CART_001_AddSingleProductToCart_20260202_211050.png` | Add to cart | 02/02/2026 21:10:50 |
| `FAILED_TC_CART_001_AddSingleProductToCart_20260202_211542.png` | Add to cart | 02/02/2026 21:15:42 |

### Logs & Reports

| Artifact | Đường dẫn | Mô tả |
|----------|-----------|-------|
| **HTML Report** | `test-output/reports/TestReport_20260202_000141.html` | ExtentReport chi tiết |
| **Test Cases** | `TestCase_Design_Document.csv` | Tài liệu thiết kế test case |
| **Config** | `target/test-classes/config.properties` | Cấu hình test |
| **TestNG XML** | `testng.xml` | Test suite configuration |

### Cần đính kèm thêm

- [ ] Appium Server logs
- [ ] Android device logs (logcat)
- [ ] CI/CD build logs (nếu có)
- [ ] Video recording (nếu enable)

---

## 📝 CONCLUSION

### Tóm tắt

| Metric | Value |
|--------|-------|
| **Overall Status** | 🔴 **BLOCKED** |
| **Root Cause** | Appium Driver không được khởi tạo |
| **Tests Executed** | 0/19 (0%) |
| **Blocking Issue** | DEF-001: WebDriverWait null driver |

### Kết luận

❌ **Lần chạy test này KHÔNG THÀNH CÔNG** do lỗi automation framework (driver = null).

⚠️ **Chưa thể đánh giá chất lượng ứng dụng** vì không có test case nào được thực thi đầy đủ.

✅ **Cần hành động ngay**: Fix driver initialization và re-run test suite.

---

**Báo cáo được tạo bởi:** Lý Chí Chương  
**Ngày tạo báo cáo:** 02/01/2026  
**Framework:** Appium + TestNG + ExtentReports  
**Version:** 1.0-SNAPSHOT
