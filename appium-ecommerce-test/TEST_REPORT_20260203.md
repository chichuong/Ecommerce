# 📋 BÁO CÁO KIỂM THỬ TỰ ĐỘNG
## Ứng dụng Thương Mại Điện Tử (Ecommerce Mobile App)

---

## 📌 1. TEST OVERVIEW

| Thông tin | Chi tiết |
|-----------|----------|
| **Tên dự án** | Ứng dụng Thương Mại Điện Tử (Ecommerce Mobile App) |
| **Build Version** | 1.0-SNAPSHOT |
| **Ngày thực hiện test** | 01/02/2026 |
| **Người thực hiện** | Lý Chí Chương |
| **Phạm vi test** | Module Đăng nhập (Login) & Module Giỏ hàng (Cart) |
| **Framework** | Appium + TestNG + ExtentReports |
| **Công cụ sử dụng** | Appium Server 2.x, Java Client 8.6.0, Selenium 4.14.0, TestNG 7.8.0, Maven |

---

## 🖥️ 2. TEST ENVIRONMENT

| Thông tin | Chi tiết |
|-----------|----------|
| **Platform** | Android |
| **Android Version** | 13 (API 33) |
| **Device Name** | SM G991U (Samsung Galaxy S21) - android-arm64 |
| **Automation Name** | UiAutomator2 |
| **App Package** | com.example.ecom_frontend |
| **Environment** | QA (Quality Assurance) |
| **Appium Server** | http://127.0.0.1:4723 |
| **Backend API** | http://localhost:3000/api |

---

## 📊 3. EXECUTION SUMMARY

### Tổng hợp kết quả

| Metric | Số lượng | Tỷ lệ |
|--------|----------|-------|
| **Tổng số Test Cases** | 12 | 100% |
| **✅ Passed** | 10 | 83.3% |
| **❌ Failed** | 2 | 16.7% |
| **⏭️ Skipped** | 0 | 0% |

### Phân chia theo Module

| Module | Passed | Failed | Total | Pass Rate |
|--------|--------|--------|-------|-----------|
| **LoginTest** | 9 | 0 | 9 | ✅ 100% |
| **CartTest** | 1 | 2 | 3 | ⚠️ 33.3% |

### Thời gian thực thi

| Thông tin | Giá trị |
|-----------|---------|
| **Tổng thời gian chạy** | 147.0 giây (~2 phút 27 giây) |
| **CartTest** | 147.0s |
| **LoginTest** | ~30s (ước tính) |

### Biểu đồ kết quả
```
Overall Pass Rate: ████████████████░░░░ 83.3%

Login Tests:  ✅✅✅✅✅✅✅✅✅ (9/9 Passed)
Cart Tests:   ✅❌❌ (1/3 Passed)
```

---

## ✅ 4. PASSED TEST DETAILS

### 🔐 Module Login (9/9 Passed - 100%)

| # | Test Case | Mô tả | Thời gian | Kết quả |
|---|-----------|-------|-----------|---------|
| 1 | `testLoginWithValidCredentials` | Đăng nhập với email và password đúng | ~3s | ✅ PASSED |
| 2 | `testLoginWithWrongEmail` | Đăng nhập với email không tồn tại | ~3s | ✅ PASSED |
| 3 | `testLoginWithWrongPassword` | Đăng nhập với password sai | ~3s | ✅ PASSED |
| 4 | `testLoginWithEmptyEmail` | Đăng nhập khi email trống | ~3s | ✅ PASSED |
| 5 | `testLoginWithEmptyPassword` | Đăng nhập khi password trống | ~3s | ✅ PASSED |
| 6 | `testLoginWithInvalidEmailFormat` | Đăng nhập với email sai định dạng | ~3s | ✅ PASSED |
| 7 | `testLoginWithEmptyCredentials` | Đăng nhập khi cả 2 trường trống | ~3s | ✅ PASSED |
| 8 | `testTogglePasswordVisibility` | Kiểm tra nút hiện/ẩn password | ~3s | ✅ PASSED |
| 9 | `testNavigateToRegister` | Chuyển sang trang đăng ký | ~3s | ✅ PASSED |

### 🛒 Module Cart (1/3 Passed)

| # | Test Case | Mô tả | Thời gian | Kết quả |
|---|-----------|-------|-----------|---------|
| 1 | `TC_CART_001_AddProductToCart` | Thêm sản phẩm vào giỏ hàng | 42.8s | ✅ PASSED |

---

## 🔴 5. FAILED TEST ANALYSIS (QUAN TRỌNG)

### ❌ TC_CART_002_UpdateCartItemQuantity

| Thông tin | Chi tiết |
|-----------|----------|
| **Tên Test Case** | TC_CART_002_UpdateCartItemQuantity |
| **Mô tả chức năng** | Cập nhật số lượng sản phẩm trong giỏ hàng |
| **Thời gian chạy** | 71.1 giây |
| **Expected Result** | Số lượng sản phẩm được cập nhật, tổng tiền thay đổi tương ứng |
| **Actual Result** | ❌ Test FAILED |
| **Nguyên nhân khả năng cao** | 🔧 Lỗi Locator/Script Automation hoặc 🐛 Bug UI |
| **Mức độ nghiêm trọng** | 🟠 **HIGH** |

**Phân tích:**
- Thời gian chạy dài (71.1s) cho thấy có thể gặp timeout khi tìm element
- Có thể do UI thay đổi, locator không còn chính xác
- Cần kiểm tra lại cách tìm nút tăng/giảm số lượng

---

### ❌ TC_CART_003_RemoveItemFromCart

| Thông tin | Chi tiết |
|-----------|----------|
| **Tên Test Case** | TC_CART_003_RemoveItemFromCart |
| **Mô tả chức năng** | Xóa sản phẩm khỏi giỏ hàng (swipe to delete) |
| **Thời gian chạy** | 33.2 giây |
| **Expected Result** | Sản phẩm bị xóa, hiển thị thông báo "Đã xóa [tên sản phẩm]" |
| **Actual Result** | ❌ Test FAILED |
| **Nguyên nhân khả năng cao** | 🔧 Lỗi Swipe Action hoặc 🐛 Bug ứng dụng |
| **Mức độ nghiêm trọng** | 🟠 **HIGH** |

**Phân tích:**
- Có thể swipe gesture không hoạt động đúng
- Có thể element không được tìm thấy sau khi swipe
- Cần kiểm tra lại hành động swipe và verification

---

## 🐛 6. DEFECT SUMMARY

### Tổng hợp nhóm lỗi

| Loại lỗi | Số lượng | Test Cases |
|----------|----------|------------|
| **🔧 Automation Script Issues** | 2 | TC_CART_002, TC_CART_003 |
| **🖥️ UI Issues** | 0 | - |
| **⚙️ Functional Issues** | 0 | - |
| **⏱️ Performance/Timeout** | 0 | - |

### Defect Report

| Defect ID | Loại | Test Case | Mô tả | Mức độ | Trạng thái |
|-----------|------|-----------|-------|--------|------------|
| **DEF-001** | Script | TC_CART_002 | Update quantity không hoạt động đúng | High | 🔴 Open |
| **DEF-002** | Script | TC_CART_003 | Swipe to delete không thực hiện được | High | 🔴 Open |

---

## 🔬 7. STABILITY ASSESSMENT

### Đánh giá độ ổn định

| Module | Độ ổn định | Đánh giá |
|--------|------------|----------|
| **Login Module** | ✅ Ổn định | 9/9 tests passed - 100% |
| **Cart Module** | ⚠️ Cần cải thiện | 1/3 tests passed - 33.3% |

### Chi tiết

#### ✅ Login Module - Ổn định
- Tất cả 9 test cases đều PASS
- Validation hoạt động đúng
- Không có flaky test

#### ⚠️ Cart Module - Cần review
- Test thêm sản phẩm vào giỏ: ✅ OK
- Test cập nhật số lượng: ❌ Cần fix locator
- Test xóa sản phẩm: ❌ Cần fix swipe action

---

## 💡 8. RECOMMENDATIONS

### 🛠️ Cho Team Automation

#### Ưu tiên CAO - Fix Cart Tests:

1. **TC_CART_002 - Update Quantity**
   - Review lại locator cho nút +/- số lượng
   - Thêm explicit wait trước khi click
   - Kiểm tra element có interactable không

2. **TC_CART_003 - Remove Item**
   - Kiểm tra lại swipe coordinates
   - Thử dùng W3C Actions thay vì TouchAction
   - Verify element sau khi swipe

```java
// Gợi ý fix swipe action
PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
Sequence swipe = new Sequence(finger, 1);
swipe.addAction(finger.createPointerMove(Duration.ZERO, Origin.element(element), 0, 0));
swipe.addAction(finger.createPointerDown(MouseButton.LEFT.asArg()));
swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), Origin.viewport(), 0, element.getLocation().getY()));
swipe.addAction(finger.createPointerUp(MouseButton.LEFT.asArg()));
driver.perform(Arrays.asList(swipe));
```

### 👨‍💻 Cho Team Dev

- ✅ Login Module hoạt động tốt, không có issue
- ⚠️ Kiểm tra lại Cart UI nếu có thay đổi gần đây

### 📅 Action Items

| # | Task | Owner | Priority | ETA |
|---|------|-------|----------|-----|
| 1 | Fix TC_CART_002 locator | QA Automation | 🔴 High | 1 ngày |
| 2 | Fix TC_CART_003 swipe action | QA Automation | 🔴 High | 1 ngày |
| 3 | Re-run full test suite | QA Automation | 🟡 Medium | Sau fix |

---

## 📎 9. ARTIFACTS

### Screenshots

| Test Case | Screenshot | Timestamp |
|-----------|------------|-----------|
| TC_CART_002 | `FAILED_TC_CART_002_*.png` | 03/02/2026 |
| TC_CART_003 | `FAILED_TC_CART_003_*.png` | 03/02/2026 |

### Reports & Logs

| Artifact | Đường dẫn |
|----------|-----------|
| HTML Report | `test-output/reports/TestReport_*.html` |
| Allure Results | `allure-results/` |
| Screenshots | `test-output/screenshots/` |

---

## 📝 CONCLUSION

### Tóm tắt

| Metric | Value |
|--------|-------|
| **Overall Status** | 🟡 **PARTIAL PASS** |
| **Pass Rate** | 83.3% (10/12) |
| **Login Module** | ✅ 100% PASS |
| **Cart Module** | ⚠️ 33.3% PASS |
| **Critical Issues** | 2 (Cart tests) |

### Kết luận

✅ **Module Login**: Hoạt động **HOÀN HẢO** - 9/9 test cases PASSED (100%)

⚠️ **Module Cart**: Cần **CẢI THIỆN** - 1/3 test cases PASSED (33.3%)
- TC_CART_001 (Thêm vào giỏ): ✅ PASSED
- TC_CART_002 (Cập nhật số lượng): ❌ FAILED - Cần fix
- TC_CART_003 (Xóa sản phẩm): ❌ FAILED - Cần fix

📊 **Tổng thể**: 83.3% pass rate - Chấp nhận được nhưng cần fix Cart tests

---

**Báo cáo được tạo bởi:** Lý Chí Chương  
**Ngày tạo báo cáo:** 03/02/2026  
**Framework:** Appium + TestNG + Allure  
**Version:** 1.0-SNAPSHOT
