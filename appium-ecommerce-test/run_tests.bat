@echo off
chcp 65001 >nul
title 🛒 Ecommerce Test - Ly Chi Chuong

echo.
echo ╔═══════════════════════════════════════════════════════════════════╗
echo ║                                                                   ║
echo ║   🛒 ECOMMERCE MOBILE APP - AUTOMATION TEST SUITE                 ║
echo ║                                                                   ║
echo ║   👤 Tester: Ly Chi Chuong                                        ║
echo ║   📅 Date: 03/02/2026                                             ║
echo ║                                                                   ║
echo ╚═══════════════════════════════════════════════════════════════════╝
echo.

echo ═══════════════════════════════════════════════════════════════════
echo   📋 TEST CASES TO RUN (12 total):
echo ═══════════════════════════════════════════════════════════════════
echo.
echo   🔐 LOGIN MODULE (9 tests):
echo      1. testLoginWithValidCredentials
echo      2. testLoginWithWrongEmail
echo      3. testLoginWithWrongPassword
echo      4. testLoginWithEmptyEmail
echo      5. testLoginWithEmptyPassword
echo      6. testLoginWithInvalidEmailFormat
echo      7. testLoginWithEmptyCredentials
echo      8. testTogglePasswordVisibility
echo      9. testNavigateToRegister
echo.
echo   🛒 CART MODULE (3 tests):
echo      1. TC_CART_001_AddProductToCart
echo      2. TC_CART_002_UpdateCartItemQuantity
echo      3. TC_CART_003_RemoveItemFromCart
echo.
echo ═══════════════════════════════════════════════════════════════════
echo.

echo 📋 MENU:
echo    [1] 🚀 Run ALL 12 tests + Open Allure Report
echo    [2] 🔐 Run LOGIN tests only (9 tests)
echo    [3] 🛒 Run CART tests only (3 tests)
echo    [4] 📊 Open Allure Report (previous results)
echo    [5] 📄 Open ExtentReport HTML
echo    [0] ❌ Exit
echo.

set /p choice="👉 Chon option (0-5): "

if "%choice%"=="1" goto run_all
if "%choice%"=="2" goto run_login
if "%choice%"=="3" goto run_cart
if "%choice%"=="4" goto open_allure
if "%choice%"=="5" goto open_extent
if "%choice%"=="0" goto end

echo ❌ Invalid choice!
pause
goto end

:run_all
echo.
echo ═══════════════════════════════════════════════════════════════════
echo   🧹 Cleaning previous results...
echo ═══════════════════════════════════════════════════════════════════
if exist allure-results rmdir /s /q allure-results
mkdir allure-results
copy src\test\resources\categories.json allure-results\ >nul 2>&1
copy src\test\resources\environment.properties allure-results\ >nul 2>&1

echo.
echo ═══════════════════════════════════════════════════════════════════
echo   🚀 Running ALL 12 tests (Login + Cart)...
echo ═══════════════════════════════════════════════════════════════════
echo.

call mvn clean test -DsuiteXmlFile=testng-selected.xml

echo.
echo ═══════════════════════════════════════════════════════════════════
echo   📊 Generating Allure Report...
echo ═══════════════════════════════════════════════════════════════════
echo.
echo   🌐 Opening report in browser...
echo   (Press Ctrl+C to stop server)
echo.
call allure serve allure-results
goto end

:run_login
echo.
echo ═══════════════════════════════════════════════════════════════════
echo   🧹 Cleaning previous results...
echo ═══════════════════════════════════════════════════════════════════
if exist allure-results rmdir /s /q allure-results
mkdir allure-results
copy src\test\resources\categories.json allure-results\ >nul 2>&1

echo.
echo ═══════════════════════════════════════════════════════════════════
echo   🔐 Running LOGIN tests only (9 tests)...
echo ═══════════════════════════════════════════════════════════════════
echo.

call mvn clean test -Dtest=LoginTest#testLoginWithValidCredentials+testLoginWithWrongEmail+testLoginWithWrongPassword+testLoginWithEmptyEmail+testLoginWithEmptyPassword+testLoginWithInvalidEmailFormat+testLoginWithEmptyCredentials+testTogglePasswordVisibility+testNavigateToRegister

echo.
call allure serve allure-results
goto end

:run_cart
echo.
echo ═══════════════════════════════════════════════════════════════════
echo   🧹 Cleaning previous results...
echo ═══════════════════════════════════════════════════════════════════
if exist allure-results rmdir /s /q allure-results
mkdir allure-results
copy src\test\resources\categories.json allure-results\ >nul 2>&1

echo.
echo ═══════════════════════════════════════════════════════════════════
echo   🛒 Running CART tests only (3 tests)...
echo ═══════════════════════════════════════════════════════════════════
echo.

call mvn clean test -Dtest=CartTest#TC_CART_001_AddProductToCart+TC_CART_002_UpdateCartItemQuantity+TC_CART_003_RemoveItemFromCart

echo.
call allure serve allure-results
goto end

:open_allure
echo.
echo ═══════════════════════════════════════════════════════════════════
echo   📊 Opening Allure Report...
echo ═══════════════════════════════════════════════════════════════════
if not exist allure-results (
    echo ❌ No allure-results found! Run tests first.
    pause
    goto end
)
call allure serve allure-results
goto end

:open_extent
echo.
echo ═══════════════════════════════════════════════════════════════════
echo   📄 Opening ExtentReport...
echo ═══════════════════════════════════════════════════════════════════
for /f "delims=" %%i in ('dir /b /o-d test-output\reports\TestReport_*.html 2^>nul') do (
    start "" "test-output\reports\%%i"
    goto end
)
echo ❌ No ExtentReport found! Run tests first.
pause
goto end

:end
echo.
echo ═══════════════════════════════════════════════════════════════════
echo   👋 Done! Goodbye!
echo ═══════════════════════════════════════════════════════════════════
