@echo off
echo Setting ANDROID_HOME environment variable...
set ANDROID_HOME=C:\Users\USER\AppData\Local\Android\Sdk
set ANDROID_SDK_ROOT=C:\Users\USER\AppData\Local\Android\Sdk
set PATH=%PATH%;%ANDROID_HOME%\platform-tools;%ANDROID_HOME%\tools

echo ANDROID_HOME = %ANDROID_HOME%
echo.
echo Checking if adb is available...
adb devices
echo.
echo Starting Appium server on port 4723...
echo Press Ctrl+C to stop the server
echo.
appium --port 4723
