@echo off
echo ============================================
echo   GENERATE ALLURE HTML REPORT
echo ============================================
echo.

REM Generate static HTML report
echo Generating static HTML report...
call mvn allure:report

echo.
echo ============================================
echo   Report generated at: target/site/allure-maven-plugin/index.html
echo ============================================

REM Open in browser
start "" "target\site\allure-maven-plugin\index.html"

pause
