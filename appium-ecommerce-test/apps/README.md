# Apps Directory

Place your APK/IPA files here:
- `app-debug.apk` - Android debug build
- `Runner.app` - iOS app bundle

## Build Instructions

### Android
```bash
cd ecom_frontend
flutter build apk --debug
cp build/app/outputs/flutter-apk/app-debug.apk ../appium-ecommerce-test/apps/
```

### iOS (macOS only)
```bash
cd ecom_frontend
flutter build ios --debug
cp -r build/ios/Debug-iphonesimulator/Runner.app ../appium-ecommerce-test/apps/
```

Note: Do not commit APK/IPA files to version control.
