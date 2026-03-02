@echo off
echo ============================================
echo   ALLURE REPORT - ECOMMERCE TEST SUITE
echo ============================================
echo.

REM Clean previous results
echo [1/4] Cleaning previous Allure results...
if exist allure-results rmdir /s /q allure-results
if exist allure-report rmdir /s /q allure-report

REM Run tests
echo [2/4] Running tests...
call mvn clean test -DsuiteXmlFile=testng.xml

REM Generate and serve report
echo [3/4] Generating Allure report...
echo [4/4] Opening Allure report in browser (real-time)...
echo.
echo ============================================
echo   Report will open automatically!
echo   Press Ctrl+C to stop the server
echo ============================================

call mvn allure:serve

pause
