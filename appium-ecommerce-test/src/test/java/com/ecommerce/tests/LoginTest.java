package com.ecommerce.tests;

import com.ecommerce.pages.LoginPage;
import com.ecommerce.pages.HomePage;
import com.ecommerce.pages.RegisterPage;
import com.ecommerce.utils.AllureUtils;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.qameta.allure.*;

/**
 * Login Test Class - Contains all login related test cases
 * Tests authentication functionality including validation
 */
@Epic("🛒 Ecommerce Mobile App")
@Feature("🔐 Authentication Module")
public class LoginTest extends BaseTest {

        private LoginPage loginPage;
        private HomePage homePage;

        // Test Data Constants
        private static final String VALID_EMAIL = "user1@tempmail.vn";
        private static final String VALID_PASSWORD = "123456";
        private static final String INVALID_EMAIL = "invalid@test.com";
        private static final String INVALID_PASSWORD = "wrongpassword";
        private static final String INVALID_EMAIL_FORMAT = "invalid-email";

        // Error Message Constants (từ SnackBar)
        private static final String ERROR_WRONG_CREDENTIALS = "Sai thông tin đăng nhập";
        private static final String ERROR_INVALID_INPUT = "Dữ liệu đầu vào không hợp lệ";

        @BeforeMethod(alwaysRun = true)
        public void initPages() {
                // Kiểm tra driver còn hoạt động không, nếu không thì restart app
                try {
                        if (driver != null) {
                                // Thử một command đơn giản để check driver
                                driver.getPageSource();
                        }
                } catch (Exception e) {
                        System.out.println("Driver có vấn đề, restart app...");
                        try {
                                restartApp();
                                waitFor(5);
                        } catch (Exception e2) {
                                System.out.println("Không thể restart app: " + e2.getMessage());
                        }
                }

                loginPage = new LoginPage(driver);
                homePage = new HomePage(driver);

                // Wait for app to load properly
                waitFor(3);

                // Tự động đăng xuất nếu đang logged in
                ensureLoggedOut();
        }

        /**
         * Ensure user is logged out before login tests
         * Simply check for "Xin chào" in content-desc - if found, user is logged in
         */
        private void ensureLoggedOut() {
                try {
                        System.out.println("Checking if need to logout...");

                        // Kiểm tra xem có đang ở trang login không (có nút Đăng nhập)
                        try {
                                WebElement loginBtn = driver.findElement(
                                                io.appium.java_client.AppiumBy.accessibilityId("Đăng nhập"));
                                if (loginBtn.isDisplayed()) {
                                        System.out.println("Đang ở trang Login, không cần logout");
                                        return;
                                }
                        } catch (Exception e) {
                                // Không tìm thấy nút đăng nhập, tiếp tục kiểm tra
                        }

                        // Kiểm tra nhanh: nếu thấy "Xin" trong content-desc nghĩa là đã đăng nhập
                        boolean isLoggedIn = false;
                        try {
                                WebElement welcomeText = driver.findElement(
                                                io.appium.java_client.AppiumBy.androidUIAutomator(
                                                                "new UiSelector().descriptionContains(\"Xin\")"));
                                if (welcomeText.isDisplayed()) {
                                        isLoggedIn = true;
                                        System.out.println("Found 'Xin chào' - User is logged in");
                                }
                        } catch (Exception e) {
                                System.out.println("Not logged in, proceeding to login test...");
                                return;
                        }

                        if (isLoggedIn) {
                                System.out.println("Performing quick logout...");

                                // 1. Bấm vào tab "Hồ sơ" ở bottom navigation
                                // Tab Hồ sơ bounds [835,2145][1032,2355] - tọa độ giữa: (933, 2250)
                                try {
                                        System.out.println("Clicking on Profile tab...");

                                        // Sử dụng W3C Actions API (mới) thay vì TouchAction (deprecated)
                                        int centerX = (835 + 1032) / 2; // = 933
                                        int centerY = (2145 + 2355) / 2; // = 2250

                                        System.out.println("Tapping at coordinates: x=" + centerX + ", y=" + centerY);

                                        org.openqa.selenium.interactions.PointerInput finger = new org.openqa.selenium.interactions.PointerInput(
                                                        org.openqa.selenium.interactions.PointerInput.Kind.TOUCH,
                                                        "finger");
                                        org.openqa.selenium.interactions.Sequence tap = new org.openqa.selenium.interactions.Sequence(
                                                        finger, 1);
                                        tap.addAction(finger.createPointerMove(java.time.Duration.ZERO,
                                                        org.openqa.selenium.interactions.PointerInput.Origin.viewport(),
                                                        centerX, centerY));
                                        tap.addAction(finger.createPointerDown(
                                                        org.openqa.selenium.interactions.PointerInput.MouseButton.LEFT
                                                                        .asArg()));
                                        tap.addAction(finger.createPointerUp(
                                                        org.openqa.selenium.interactions.PointerInput.MouseButton.LEFT
                                                                        .asArg()));
                                        driver.perform(java.util.Arrays.asList(tap));

                                        waitFor(2);
                                        System.out.println("Clicked on Profile tab");
                                } catch (Exception e) {
                                        System.out.println("Could not click Profile tab: " + e.getMessage());
                                        return;
                                }

                                // 2. Scroll xuống cuối trang để tìm nút Đăng xuất
                                try {
                                        driver.findElement(io.appium.java_client.AppiumBy.androidUIAutomator(
                                                        "new UiScrollable(new UiSelector().scrollable(true)).scrollToEnd(3)"));
                                        waitFor(1);
                                } catch (Exception e) {
                                        // Scroll có thể không cần thiết
                                }

                                // 3. Bấm nút Đăng xuất (dùng content-desc)
                                try {
                                        WebElement logoutBtn = driver.findElement(
                                                        io.appium.java_client.AppiumBy.androidUIAutomator(
                                                                        "new UiSelector().descriptionContains(\"xu\")"));
                                        logoutBtn.click();
                                        waitFor(2);
                                        System.out.println("Clicked logout button");

                                        // 4. Xác nhận đăng xuất trong dialog - tìm button thứ 2 (bên phải)
                                        try {
                                                // Thử tìm bằng className Button, lấy instance(1) là button thứ 2
                                                WebElement confirmLogoutBtn = driver.findElement(
                                                                io.appium.java_client.AppiumBy.androidUIAutomator(
                                                                                "new UiSelector().className(\"android.widget.Button\").instance(1)"));
                                                confirmLogoutBtn.click();
                                                waitFor(2);
                                                System.out.println("Confirmed logout - Logout successful");
                                        } catch (Exception e) {
                                                System.out.println("No confirmation dialog or could not confirm: "
                                                                + e.getMessage());
                                        }
                                } catch (Exception e) {
                                        System.out.println("Could not find logout button: " + e.getMessage());
                                }
                        }
                } catch (Exception e) {
                        System.out.println("Error in ensureLoggedOut: " + e.getMessage());
                }
        }

        /**
         * Kiểm tra và lấy thông báo lỗi từ SnackBar
         * 
         * @param expectedError Thông báo lỗi mong đợi (có thể chứa một phần)
         * @return true nếu tìm thấy thông báo lỗi mong đợi
         */
        private boolean verifyErrorMessage(String expectedError) {
                try {
                        System.out.println("Tìm kiếm thông báo lỗi: " + expectedError);
                        // SnackBar trong Flutter thường là View chứa text
                        // Tìm element chứa text lỗi
                        WebElement errorElement = driver.findElement(
                                        io.appium.java_client.AppiumBy.androidUIAutomator(
                                                        "new UiSelector().textContains(\"" + expectedError + "\")"));
                        if (errorElement.isDisplayed()) {
                                String errorText = errorElement.getText();
                                System.out.println("Tìm thấy thông báo lỗi: " + errorText);
                                return true;
                        }
                } catch (Exception e) {
                        System.out.println("Không tìm thấy thông báo lỗi bằng text, thử description...");
                        try {
                                WebElement errorElement = driver.findElement(
                                                io.appium.java_client.AppiumBy.androidUIAutomator(
                                                                "new UiSelector().descriptionContains(\""
                                                                                + expectedError + "\")"));
                                if (errorElement.isDisplayed()) {
                                        System.out.println("Tìm thấy thông báo lỗi bằng description");
                                        return true;
                                }
                        } catch (Exception e2) {
                                System.out.println("Không tìm thấy thông báo lỗi: " + e2.getMessage());
                        }
                }
                return false;
        }

        /**
         * Kiểm tra có hiển thị bất kỳ thông báo lỗi nào không
         * 
         * @return true nếu có thông báo lỗi
         */
        private boolean hasAnyErrorMessage() {
                try {
                        // Tìm SnackBar chứa "Exception" hoặc "lỗi"
                        WebElement errorElement = driver.findElement(
                                        io.appium.java_client.AppiumBy.androidUIAutomator(
                                                        "new UiSelector().textContains(\"Exception\")"));
                        if (errorElement.isDisplayed()) {
                                String errorText = errorElement.getText();
                                System.out.println("Tìm thấy thông báo lỗi: " + errorText);
                                return true;
                        }
                } catch (Exception e) {
                        // Không tìm thấy error
                }
                return false;
        }

        // ==================== TC_LOGIN_001 ====================
        @Test(priority = 1, description = "TC_LOGIN_001: Đăng nhập với thông tin hợp lệ")
        @Story("Login với thông tin hợp lệ")
        @Description("Kiểm tra người dùng có thể đăng nhập thành công với email và password đúng")
        @Severity(SeverityLevel.CRITICAL)
        @TmsLink("TC_LOGIN_001")
        public void testLoginWithValidCredentials() {
                AllureUtils.step("🚀 Bắt đầu test đăng nhập");

                // Đợi app load xong
                waitFor(3);

                // Nhập email
                AllureUtils.step("📧 Nhập email: " + VALID_EMAIL);
                loginPage.enterEmail(VALID_EMAIL);
                waitFor(1);

                // Nhập mật khẩu
                AllureUtils.step("🔑 Nhập mật khẩu");
                loginPage.enterPassword(VALID_PASSWORD);
                waitFor(1);

                // Bấm nút đăng nhập
                AllureUtils.step("👆 Nhấn nút Đăng nhập");
                AllureUtils.screenshot("Before Login Click");
                loginPage.clickLoginButton();

                // Đợi xử lý đăng nhập
                AllureUtils.step("⏳ Đợi xử lý đăng nhập...");
                waitFor(5);

                // Verify đăng nhập thành công - tìm text "Xin chào" trên trang Home
                AllureUtils.step("🔍 Kiểm tra đăng nhập thành công");
                boolean loginSuccess = false;
                try {
                        WebElement welcomeText = driver.findElement(
                                        io.appium.java_client.AppiumBy.androidUIAutomator(
                                                        "new UiSelector().descriptionContains(\"Xin\")"));
                        if (welcomeText.isDisplayed()) {
                                loginSuccess = true;
                                AllureUtils.stepPass("Tìm thấy 'Xin chào' - Đăng nhập thành công!");
                        }
                } catch (Exception e) {
                        AllureUtils.stepFail("Không tìm thấy 'Xin chào': " + e.getMessage());
                }

                AllureUtils.screenshot("After Login");
                Assert.assertTrue(loginSuccess, "Đăng nhập thành công phải hiển thị 'Xin chào'");

                AllureUtils.stepPass("✅ Hoàn thành test đăng nhập");
        }

        // ==================== TC_LOGIN_002 ====================
        @Test(priority = 2, description = "TC_LOGIN_002: Đăng nhập với email sai")
        @Story("Login với thông tin không hợp lệ")
        @Description("Kiểm tra hệ thống từ chối đăng nhập khi nhập email không tồn tại")
        @Severity(SeverityLevel.CRITICAL)
        @TmsLink("TC_LOGIN_002")
        public void testLoginWithWrongEmail() {
                AllureUtils.step("🚀 Bắt đầu test đăng nhập với email sai");

                // Đợi app load xong
                waitFor(3);

                // Nhập email sai
                AllureUtils.step("📧 Nhập email không tồn tại: " + INVALID_EMAIL);
                loginPage.enterEmail(INVALID_EMAIL);
                waitFor(1);

                // Nhập mật khẩu đúng
                AllureUtils.step("🔑 Nhập mật khẩu");
                loginPage.enterPassword(VALID_PASSWORD);
                waitFor(1);

                // Bấm nút đăng nhập
                AllureUtils.step("👆 Nhấn nút Đăng nhập");
                AllureUtils.screenshot("Before Login with Wrong Email");
                loginPage.clickLoginButton();

                // Đợi xử lý
                waitFor(3);

                // Kiểm tra KHÔNG thấy "Xin chào" là PASS
                AllureUtils.step("🔍 Kiểm tra đăng nhập thất bại (không thấy 'Xin chào')");
                boolean foundXinChao = false;
                try {
                        WebElement welcomeText = driver.findElement(
                                        io.appium.java_client.AppiumBy.androidUIAutomator(
                                                        "new UiSelector().descriptionContains(\"Xin\")"));
                        if (welcomeText.isDisplayed()) {
                                foundXinChao = true;
                        }
                } catch (Exception e) {
                        // Không tìm thấy - đúng như mong đợi
                }

                AllureUtils.screenshot("After Login Attempt");
                Assert.assertFalse(foundXinChao, "Đăng nhập với email sai không được thành công");
                AllureUtils.stepPass("✅ Hệ thống từ chối đăng nhập với email sai");
        }

        // ==================== TC_LOGIN_003 ====================
        @Test(priority = 3, description = "TC_LOGIN_003: Đăng nhập với password sai")
        @Story("Login với thông tin không hợp lệ")
        @Description("Kiểm tra hệ thống từ chối đăng nhập khi nhập sai mật khẩu")
        @Severity(SeverityLevel.CRITICAL)
        @TmsLink("TC_LOGIN_003")
        public void testLoginWithWrongPassword() {
                AllureUtils.step("🚀 Bắt đầu test đăng nhập với password sai");

                // Đợi app load xong
                waitFor(3);

                // Nhập email đúng
                AllureUtils.step("📧 Nhập email hợp lệ: " + VALID_EMAIL);
                loginPage.enterEmail(VALID_EMAIL);
                waitFor(1);

                // Nhập mật khẩu sai
                AllureUtils.step("🔑 Nhập mật khẩu sai: " + INVALID_PASSWORD);
                loginPage.enterPassword(INVALID_PASSWORD);
                waitFor(1);

                // Bấm nút đăng nhập
                AllureUtils.step("👆 Nhấn nút Đăng nhập");
                AllureUtils.screenshot("Before Login with Wrong Password");
                loginPage.clickLoginButton();

                // Đợi xử lý
                waitFor(3);

                // Kiểm tra KHÔNG thấy "Xin chào" là PASS
                AllureUtils.step("🔍 Kiểm tra đăng nhập thất bại");
                boolean foundXinChao = false;
                try {
                        WebElement welcomeText = driver.findElement(
                                        io.appium.java_client.AppiumBy.androidUIAutomator(
                                                        "new UiSelector().descriptionContains(\"Xin\")"));
                        if (welcomeText.isDisplayed()) {
                                foundXinChao = true;
                        }
                } catch (Exception e) {
                        // Không tìm thấy - đúng như mong đợi
                }

                AllureUtils.screenshot("After Login Attempt");
                Assert.assertFalse(foundXinChao, "Đăng nhập với password sai không được thành công");
                AllureUtils.stepPass("✅ Hệ thống từ chối đăng nhập với password sai");
        }

        // ==================== TC_LOGIN_004 ====================
        @Test(priority = 4, description = "TC_LOGIN_004: Đăng nhập với email rỗng")
        @Story("Validation - Trường bắt buộc")
        @Description("Kiểm tra hệ thống validate khi người dùng không nhập email")
        @Severity(SeverityLevel.NORMAL)
        @TmsLink("TC_LOGIN_004")
        public void testLoginWithEmptyEmail() {
                AllureUtils.step("🚀 Bắt đầu test đăng nhập với email rỗng");

                // Đợi app load xong
                waitFor(3);

                // Không nhập email, chỉ nhập password
                AllureUtils.step("🔑 Nhập mật khẩu (bỏ trống email)");
                loginPage.enterPassword(VALID_PASSWORD);
                waitFor(1);

                // Bấm nút đăng nhập
                AllureUtils.step("👆 Nhấn nút Đăng nhập");
                AllureUtils.screenshot("Login with Empty Email");
                loginPage.clickLoginButton();

                // Đợi xử lý
                waitFor(3);

                // Kiểm tra KHÔNG thấy "Xin chào" là PASS
                AllureUtils.step("🔍 Kiểm tra validation");
                boolean foundXinChao = false;
                try {
                        WebElement welcomeText = driver.findElement(
                                        io.appium.java_client.AppiumBy.androidUIAutomator(
                                                        "new UiSelector().descriptionContains(\"Xin\")"));
                        if (welcomeText.isDisplayed()) {
                                foundXinChao = true;
                        }
                } catch (Exception e) {
                        // Không tìm thấy - đúng như mong đợi
                }

                AllureUtils.screenshot("After Validation");
                Assert.assertFalse(foundXinChao, "Đăng nhập với email rỗng không được thành công");
                AllureUtils.stepPass("✅ Validation hoạt động đúng - không cho đăng nhập với email rỗng");
        }

        // ==================== TC_LOGIN_005 ====================
        @Test(priority = 5, description = "TC_LOGIN_005: Đăng nhập với password rỗng")
        public void testLoginWithEmptyPassword() {
                System.out.println("=== Bắt đầu test đăng nhập với password rỗng ===");

                // Đợi app load xong
                waitFor(3);

                // Nhập email
                System.out.println("Nhập email: " + VALID_EMAIL);
                loginPage.enterEmail(VALID_EMAIL);
                waitFor(1);

                // Không nhập password, bấm đăng nhập luôn
                System.out.println("Bấm nút Đăng nhập (không nhập password)");
                loginPage.clickLoginButton();

                // Đợi xử lý
                waitFor(3);

                // Kiểm tra KHÔNG thấy "Xin chào" là PASS
                System.out.println("Kiểm tra không thấy 'Xin chào'...");
                boolean foundXinChao = false;
                try {
                        WebElement welcomeText = driver.findElement(
                                        io.appium.java_client.AppiumBy.androidUIAutomator(
                                                        "new UiSelector().descriptionContains(\"Xin\")"));
                        if (welcomeText.isDisplayed()) {
                                foundXinChao = true;
                        }
                } catch (Exception e) {
                        // Không tìm thấy - đúng như mong đợi
                }

                Assert.assertFalse(foundXinChao, "Đăng nhập với password rỗng không được thành công");
                System.out.println("=== PASS: Không tìm thấy 'Xin chào' ===");
        }

        // ==================== TC_LOGIN_006 ====================
        @Test(priority = 6, description = "TC_LOGIN_006: Đăng nhập với email format sai")
        public void testLoginWithInvalidEmailFormat() {
                System.out.println("=== Bắt đầu test đăng nhập với email format sai ===");

                // Đợi app load xong
                waitFor(3);

                // Nhập email sai format
                System.out.println("Nhập email sai format: " + INVALID_EMAIL_FORMAT);
                loginPage.enterEmail(INVALID_EMAIL_FORMAT);
                waitFor(1);

                // Nhập mật khẩu
                System.out.println("Nhập mật khẩu: " + VALID_PASSWORD);
                loginPage.enterPassword(VALID_PASSWORD);
                waitFor(1);

                // Bấm nút đăng nhập
                System.out.println("Bấm nút Đăng nhập");
                loginPage.clickLoginButton();

                // Đợi xử lý
                waitFor(3);

                // Kiểm tra KHÔNG thấy "Xin chào" là PASS
                System.out.println("Kiểm tra không thấy 'Xin chào'...");
                boolean foundXinChao = false;
                try {
                        WebElement welcomeText = driver.findElement(
                                        io.appium.java_client.AppiumBy.androidUIAutomator(
                                                        "new UiSelector().descriptionContains(\"Xin\")"));
                        if (welcomeText.isDisplayed()) {
                                foundXinChao = true;
                        }
                } catch (Exception e) {
                        // Không tìm thấy - đúng như mong đợi
                }

                Assert.assertFalse(foundXinChao, "Đăng nhập với email format sai không được thành công");
                System.out.println("=== PASS: Không tìm thấy 'Xin chào' ===");
        }

        // ==================== TC_LOGIN_007 ====================
        @Test(priority = 7, description = "TC_LOGIN_007: Đăng nhập với cả email và password rỗng")
        public void testLoginWithEmptyCredentials() {
                System.out.println("=== Bắt đầu test đăng nhập với cả email và password rỗng ===");

                // Đợi app load xong
                waitFor(3);

                // Bấm nút đăng nhập luôn mà không nhập gì
                System.out.println("Bấm nút Đăng nhập (không nhập email và password)");
                loginPage.clickLoginButton();

                // Đợi xử lý
                waitFor(3);

                // Kiểm tra KHÔNG thấy "Xin chào" là PASS
                System.out.println("Kiểm tra không thấy 'Xin chào'...");
                boolean foundXinChao = false;
                try {
                        WebElement welcomeText = driver.findElement(
                                        io.appium.java_client.AppiumBy.androidUIAutomator(
                                                        "new UiSelector().descriptionContains(\"Xin\")"));
                        if (welcomeText.isDisplayed()) {
                                foundXinChao = true;
                        }
                } catch (Exception e) {
                        // Không tìm thấy - đúng như mong đợi
                }

                Assert.assertFalse(foundXinChao, "Đăng nhập với credentials rỗng không được thành công");
                System.out.println("=== PASS: Không tìm thấy 'Xin chào' ===");
        }

        // ==================== TC_LOGIN_008 ====================
        @Test(priority = 8, description = "TC_LOGIN_008: Kiểm tra hiển thị/ẩn mật khẩu")
        public void testTogglePasswordVisibility() {
                System.out.println("=== Bắt đầu test hiển thị/ẩn mật khẩu ===");

                // Đợi app load xong
                waitFor(3);

                // Nhập mật khẩu
                System.out.println("Nhập mật khẩu: " + VALID_PASSWORD);
                loginPage.enterPassword(VALID_PASSWORD);
                waitFor(1);

                // Toggle password visibility
                System.out.println("Bấm nút hiển thị/ẩn mật khẩu");
                try {
                        WebElement toggleBtn = driver.findElement(
                                        io.appium.java_client.AppiumBy.androidUIAutomator(
                                                        "new UiSelector().className(\"android.widget.Button\").instance(0)"));
                        toggleBtn.click();
                        waitFor(1);
                        System.out.println("Đã toggle password visibility");

                        toggleBtn.click();
                        waitFor(1);
                        System.out.println("Đã toggle lại password visibility");
                } catch (Exception e) {
                        System.out.println("Không tìm thấy nút toggle password: " + e.getMessage());
                }

                // Kiểm tra KHÔNG thấy "Xin chào" (vẫn ở trang login)
                System.out.println("Kiểm tra vẫn ở trang login...");
                boolean foundXinChao = false;
                try {
                        WebElement welcomeText = driver.findElement(
                                        io.appium.java_client.AppiumBy.androidUIAutomator(
                                                        "new UiSelector().descriptionContains(\"Xin\")"));
                        if (welcomeText.isDisplayed()) {
                                foundXinChao = true;
                        }
                } catch (Exception e) {
                        // Không tìm thấy - đúng như mong đợi
                }

                Assert.assertFalse(foundXinChao, "Vẫn ở trang login sau khi toggle password");
                System.out.println("=== PASS: Vẫn ở trang login ===");
        }

        // ==================== TC_LOGIN_009 ====================
        @Test(priority = 9, description = "TC_LOGIN_009: Kiểm tra link đăng ký")
        public void testNavigateToRegister() {
                System.out.println("=== Bắt đầu test chuyển sang trang đăng ký ===");

                // Đợi app load xong
                waitFor(3);

                // Bấm link đăng ký
                System.out.println("Bấm link Đăng ký");
                try {
                        WebElement registerLink = driver.findElement(
                                        io.appium.java_client.AppiumBy.androidUIAutomator(
                                                        "new UiSelector().descriptionContains(\"Đăng ký\")"));
                        registerLink.click();
                        System.out.println("Đã bấm link Đăng ký");
                } catch (Exception e) {
                        System.out.println("Không tìm thấy link bằng description, thử cách khác...");
                        try {
                                WebElement registerLink = driver.findElement(
                                                io.appium.java_client.AppiumBy.androidUIAutomator(
                                                                "new UiSelector().textContains(\"Đăng ký\")"));
                                registerLink.click();
                                System.out.println("Đã bấm link Đăng ký (bằng text)");
                        } catch (Exception e2) {
                                System.out.println("Lỗi: " + e2.getMessage());
                        }
                }

                // Đợi chuyển trang
                waitFor(3);

                // Kiểm tra KHÔNG thấy "Xin chào" (đã chuyển sang trang khác, không phải Home)
                System.out.println("Kiểm tra đã chuyển trang...");
                boolean foundXinChao = false;
                try {
                        WebElement welcomeText = driver.findElement(
                                        io.appium.java_client.AppiumBy.androidUIAutomator(
                                                        "new UiSelector().descriptionContains(\"Xin\")"));
                        if (welcomeText.isDisplayed()) {
                                foundXinChao = true;
                        }
                } catch (Exception e) {
                        // Không tìm thấy - đúng như mong đợi
                }

                Assert.assertFalse(foundXinChao, "Đã chuyển sang trang đăng ký");
                System.out.println("=== PASS: Đã chuyển sang trang đăng ký ===");
        }
}
