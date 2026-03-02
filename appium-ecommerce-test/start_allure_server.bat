@echo off
echo ============================================
echo   ALLURE LIVE REPORT SERVER
echo ============================================
echo.

REM Check if allure-results exists
if not exist allure-results (
    echo Creating allure-results folder...
    mkdir allure-results
)

echo Starting Allure Live Server...
echo.
echo ============================================
echo   Report will auto-refresh when tests run!
echo   Press Ctrl+C to stop the server
echo ============================================
echo.

allure serve allure-results --port 9999

pause
