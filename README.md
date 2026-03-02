# 🛒 Ecommerce - Ứng dụng Thương mại Điện tử

[![Flutter](https://img.shields.io/badge/Flutter-3.9.2-02569B?logo=flutter)](https://flutter.dev/)
[![Node.js](https://img.shields.io/badge/Node.js-Express-339933?logo=node.js)](https://nodejs.org/)
[![MongoDB](https://img.shields.io/badge/MongoDB-Mongoose-47A248?logo=mongodb)](https://www.mongodb.com/)
[![Appium](https://img.shields.io/badge/Appium-8.6.0-662D91?logo=appium)](https://appium.io/)
[![TestNG](https://img.shields.io/badge/TestNG-7.8.0-CD6133)](https://testng.org/)

Dự án **Ecommerce** là một ứng dụng thương mại điện tử đa nền tảng (Android/iOS) hoàn chỉnh, bao gồm **Frontend Flutter**, **Backend Node.js** và bộ **kiểm thử tự động Appium**. Hệ thống hỗ trợ nhiều vai trò người dùng, tích hợp thanh toán VNPay, chat realtime qua Socket.io và ví điện tử.

---

## 📋 Mục lục

1. [Tổng quan](#-tổng-quan)
2. [Kiến trúc hệ thống](#-kiến-trúc-hệ-thống)
3. [Công nghệ sử dụng](#-công-nghệ-sử-dụng)
4. [Yêu cầu hệ thống](#-yêu-cầu-hệ-thống)
5. [Cài đặt và Chạy](#-cài-đặt-và-chạy)
   - [Backend](#51-backend-ecom_backend)
   - [Frontend](#52-frontend-ecom_frontend)
   - [Kiểm thử tự động](#53-kiểm-thử-tự-động-appium-ecommerce-test)
6. [Cấu trúc thư mục](#-cấu-trúc-thư-mục)
7. [API Endpoints](#-api-endpoints)
8. [Vai trò người dùng](#-vai-trò-người-dùng)
9. [Tính năng chính](#-tính-năng-chính)
10. [Kiểm thử tự động](#-kiểm-thử-tự-động)
11. [Biến môi trường](#-biến-môi-trường)
12. [Đóng góp](#-đóng-góp)

---

## 🔍 Tổng quan

| Thuộc tính           | Giá trị                                |
| -------------------- | -------------------------------------- |
| **Tên ứng dụng**    | Ecommerce App                          |
| **Frontend**         | Flutter (Android & iOS)                |
| **Backend**          | Node.js + Express.js                   |
| **Database**         | MongoDB (Mongoose ODM)                 |
| **Xác thực**        | JWT (Access Token + Refresh Token)     |
| **Thanh toán**       | VNPay, Ví điện tử                     |
| **Chat realtime**    | Socket.io                              |
| **Upload ảnh**      | Cloudinary                             |
| **Email**            | SendGrid                               |
| **Kiểm thử**       | Appium + TestNG + Allure Report        |

---

## 🏗 Kiến trúc hệ thống

```
┌─────────────────────────────────────────────────────────────┐
│                    Flutter Mobile App                        │
│              (Android / iOS - Dart/Flutter)                  │
│  ┌──────────┐ ┌──────────┐ ┌───────────┐ ┌──────────────┐  │
│  │ Screens  │ │ Providers│ │ Services  │ │   Widgets    │  │
│  └──────────┘ └──────────┘ └─────┬─────┘ └──────────────┘  │
└──────────────────────────────────┼──────────────────────────┘
                                   │ REST API / Socket.io
                                   ▼
┌─────────────────────────────────────────────────────────────┐
│                  Node.js + Express Backend                   │
│  ┌────────┐ ┌────────────┐ ┌──────────┐ ┌──────────────┐   │
│  │ Routes │→│ Controllers│→│ Services │→│   Models     │   │
│  └────────┘ └────────────┘ └──────────┘ └──────┬───────┘   │
│  ┌────────────────┐ ┌───────────────┐           │           │
│  │  Middleware     │ │  Socket.io    │           │           │
│  │ (Auth/CORS/...) │ │  (Chat)      │           │           │
│  └────────────────┘ └───────────────┘           │           │
└─────────────────────────────────────────────────┼───────────┘
                                                  │
                                                  ▼
┌─────────────────────┐  ┌────────────┐  ┌──────────────────┐
│      MongoDB        │  │ Cloudinary │  │    SendGrid      │
│  (Mongoose ODM)     │  │  (Images)  │  │    (Email)       │
└─────────────────────┘  └────────────┘  └──────────────────┘
```

---

## 🛠 Công nghệ sử dụng

### Frontend (Flutter)
| Công nghệ            | Phiên bản | Mô tả                            |
| --------------------- | --------- | --------------------------------- |
| Flutter SDK           | ^3.9.2    | Framework UI đa nền tảng         |
| Dart                  | ^3.9.2    | Ngôn ngữ lập trình               |
| Dio                   | ^5.9.0    | HTTP client                       |
| Provider              | ^6.1.5    | State management                  |
| SharedPreferences     | ^2.5.3    | Local storage                     |
| FlutterSecureStorage  | ^9.2.4    | Secure storage cho token          |
| Socket.io Client      | ^2.0.3    | Chat realtime                     |
| WebView Flutter       | ^4.13.0   | Tích hợp VNPay                   |
| Flutter Map           | ^7.0.2    | Hiển thị bản đồ                  |
| Image Picker          | ^1.2.0    | Chọn ảnh từ thiết bị             |
| Carousel Slider       | ^5.1.1    | Banner slide                      |

### Backend (Node.js)
| Công nghệ            | Phiên bản | Mô tả                            |
| --------------------- | --------- | --------------------------------- |
| Node.js               | LTS       | Runtime JavaScript                |
| Express.js            | ^4.19.0   | Web framework                     |
| Mongoose              | ^8.0.0    | MongoDB ODM                       |
| JWT                   | ^9.0.2    | Xác thực token                   |
| Bcrypt.js             | ^2.4.3    | Mã hóa mật khẩu                 |
| Cloudinary            | ^2.8.0    | Upload & quản lý ảnh             |
| Socket.io             | ^4.8.1    | WebSocket realtime                |
| SendGrid              | ^8.1.0    | Gửi email (OTP, thông báo)      |
| Helmet                | ^8.1.0    | Bảo mật HTTP headers             |
| Express Validator     | ^7.0.1    | Validation dữ liệu               |
| Express Rate Limit    | ^8.2.1    | Giới hạn request                 |
| Multer                | ^2.0.2    | Upload file                       |

### Kiểm thử tự động (Appium)
| Công nghệ            | Phiên bản | Mô tả                            |
| --------------------- | --------- | --------------------------------- |
| Java                  | 11+       | Ngôn ngữ viết test               |
| Appium Java Client    | 8.6.0     | Automation driver                 |
| Selenium              | 4.14.0    | WebDriver infrastructure          |
| TestNG                | 7.8.0     | Test framework                    |
| Allure                | 2.25.0    | Báo cáo test                     |
| ExtentReports         | 5.1.1     | HTML test reports                 |
| Log4j                 | 2.20.0    | Logging framework                 |
| Maven                 | 3.x       | Build & dependency management     |

---

## 📌 Yêu cầu hệ thống

### Bắt buộc
- **Node.js** >= 18.x (khuyến nghị LTS)
- **MongoDB** >= 6.x (local hoặc MongoDB Atlas)
- **Flutter SDK** >= 3.9.2
- **Dart** >= 3.9.2
- **Git**

### Cho kiểm thử tự động
- **Java JDK** >= 11
- **Maven** >= 3.8
- **Appium Server** >= 2.x
- **Android SDK** (Platform Tools, Build Tools)
- **Android Emulator** hoặc thiết bị thật
- (Tùy chọn) **Xcode** cho kiểm thử iOS

### Tài khoản dịch vụ bên thứ ba
- **MongoDB Atlas** hoặc MongoDB local
- **Cloudinary** – Quản lý hình ảnh
- **SendGrid** – Gửi email
- **VNPay** – Cổng thanh toán

---

## 🚀 Cài đặt và Chạy

### 5.1 Backend (`Ecom_backend`)

```bash
# 1. Di chuyển vào thư mục backend
cd Ecom_backend

# 2. Cài đặt dependencies
npm install

# 3. Tạo file biến môi trường
cp .env.example .env
# (Hoặc tạo file .env thủ công — xem mục "Biến môi trường" bên dưới)

# 4. Chạy ở chế độ phát triển (auto-reload)
npm run dev

# 5. Hoặc chạy ở chế độ production
npm start
```

Server sẽ khởi động tại `http://localhost:8080` (mặc định).

- Health check: `GET /`
- Admin Panel: `http://localhost:8080/admin/login.html`

### 5.2 Frontend (`ecom_frontend`)

```bash
# 1. Di chuyển vào thư mục frontend
cd ecom_frontend

# 2. Cài đặt dependencies
flutter pub get

# 3. Chạy trên Android Emulator / thiết bị thật
flutter run

# 4. Hoặc build APK
flutter build apk --release

# 5. Hoặc build iOS (chỉ trên macOS)
flutter build ios --release
```

> **Lưu ý:** Cập nhật `baseUrl` trong `lib/utils/app_config.dart` cho phù hợp với địa chỉ IP backend của bạn.

### 5.3 Kiểm thử tự động (`appium-ecommerce-test`)

```bash
# 1. Cài đặt và khởi động Appium Server
npm install -g appium
appium

# 2. Di chuyển vào thư mục test
cd appium-ecommerce-test

# 3. Cài đặt dependencies Maven
mvn clean install -DskipTests

# 4. Chạy toàn bộ test suite
mvn test

# 5. Chạy test cho Android
mvn test -Pandroid

# 6. Chạy test cho iOS
mvn test -Pios

# 7. Chạy test với Allure Report
mvn test
mvn allure:serve
```

Hoặc sử dụng các script có sẵn:
```bash
# Windows
run_tests.bat            # Chạy test
run_with_allure.bat      # Chạy test + mở Allure Report
start_appium.bat         # Khởi động Appium Server
start_allure_server.bat  # Mở Allure Report server
generate_report.bat      # Tạo báo cáo
```

---

## 📁 Cấu trúc thư mục

```
Ecommerce/
│
├── Ecom_backend/                      # 🖥 Backend Node.js
│   ├── package.json                   # Dependencies & scripts
│   ├── public/                        # Static files (Admin Panel)
│   └── src/
│       ├── server.js                  # Entry point
│       ├── config/
│       │   └── database.js            # MongoDB connection
│       ├── constants/
│       │   └── roles.js               # User roles (ADMIN, SELLER, USER, SHIPPER)
│       ├── controllers/               # Business logic handlers
│       │   ├── auth.controller.js
│       │   ├── product.controller.js
│       │   ├── cart.controller.js
│       │   ├── order.controller.js
│       │   ├── chat.controller.js
│       │   ├── wallet.controller.js
│       │   └── ...                    # 20 controllers
│       ├── middleware/
│       │   ├── authentication.js      # JWT verification
│       │   ├── authorization.js       # Role-based access
│       │   ├── cors.js                # CORS configuration
│       │   ├── errorHandler.js        # Global error handling
│       │   ├── upload.js              # Multer + Cloudinary
│       │   ├── validation.js          # Request validation
│       │   └── requestLogger.js       # HTTP request logging
│       ├── models/                    # Mongoose schemas
│       │   ├── user.model.js
│       │   ├── product.model.js
│       │   ├── order.model.js
│       │   ├── cart.model.js
│       │   ├── wallet.model.js
│       │   └── ...                    # 23 models
│       ├── routes/                    # API route definitions
│       │   ├── auth.routes.js
│       │   ├── product.routes.js
│       │   ├── vnpay.routes.js
│       │   └── ...                    # 24 route files
│       ├── services/                  # Business logic services
│       │   ├── product.service.js
│       │   ├── order.service.js
│       │   ├── reservation.service.js
│       │   └── ...                    # 19 services
│       ├── socket/
│       │   └── chat.socket.js         # Socket.io chat handler
│       └── utils/
│           ├── logger.js              # Logging utility
│           ├── env_validator.js       # Environment validation
│           ├── email.js               # SendGrid email helper
│           ├── crypto.js              # Crypto utilities
│           └── order_email.js         # Order notification emails
│
├── ecom_frontend/                     # 📱 Frontend Flutter
│   ├── pubspec.yaml                   # Dependencies
│   ├── lib/
│   │   ├── main.dart                  # Entry point
│   │   ├── app_wrapper.dart           # Auth wrapper & routing
│   │   ├── models/                    # Data models (18 files)
│   │   │   ├── user.dart
│   │   │   ├── product.dart
│   │   │   ├── cart.dart
│   │   │   ├── order.dart
│   │   │   └── ...
│   │   ├── providers/                 # State management
│   │   │   ├── auth_provider.dart
│   │   │   ├── cart_provider.dart
│   │   │   ├── category_provider.dart
│   │   │   ├── product_provider.dart
│   │   │   └── locale_provider.dart
│   │   ├── services/                  # API communication (25 files)
│   │   │   ├── api_client.dart        # Dio HTTP client
│   │   │   ├── auth_service.dart
│   │   │   ├── storage_service.dart
│   │   │   ├── socket_service.dart
│   │   │   ├── vnpay_service.dart
│   │   │   └── ...
│   │   ├── screens/                   # UI screens
│   │   │   ├── auth/                  # Đăng nhập, Đăng ký, OTP
│   │   │   ├── home/                  # Trang chủ
│   │   │   ├── product/               # Chi tiết sản phẩm
│   │   │   ├── cart/                  # Giỏ hàng
│   │   │   ├── orders/                # Quản lý đơn hàng
│   │   │   ├── payment/               # Thanh toán VNPay
│   │   │   ├── wallet/                # Ví điện tử
│   │   │   ├── chat/                  # Chat realtime
│   │   │   ├── seller/                # Dashboard Seller
│   │   │   ├── shipper/               # Giao diện Shipper
│   │   │   ├── wishlist/              # Danh sách yêu thích
│   │   │   ├── search/                # Tìm kiếm
│   │   │   ├── profile/               # Hồ sơ cá nhân
│   │   │   ├── address/               # Quản lý địa chỉ
│   │   │   ├── store/                 # Cửa hàng
│   │   │   ├── returns/               # Trả hàng
│   │   │   ├── discount/              # Mã giảm giá
│   │   │   └── ...
│   │   ├── widgets/                   # Reusable widgets
│   │   ├── utils/                     # Utilities
│   │   │   ├── app_config.dart        # API base URL config
│   │   │   └── constants.dart
│   │   ├── l10n/                      # Đa ngôn ngữ (i18n)
│   │   └── assets/                    # Hình ảnh, tài nguyên
│   ├── android/                       # Android native config
│   ├── ios/                           # iOS native config
│   └── test/                          # Unit tests
│
├── appium-ecommerce-test/             # 🧪 Automation Testing
│   ├── pom.xml                        # Maven config & dependencies
│   ├── testng.xml                     # Test suite (Android + iOS)
│   ├── testng-android.xml             # Android-only test suite
│   ├── testng-ios.xml                 # iOS-only test suite
│   ├── testng-cart.xml                # Cart test suite
│   ├── src/
│   │   ├── main/java/com/ecommerce/
│   │   │   ├── config/
│   │   │   │   ├── AppiumConfig.java      # Driver initialization
│   │   │   │   ├── DriverManager.java     # Driver lifecycle
│   │   │   │   └── TestConfig.java        # Test configuration
│   │   │   ├── pages/                     # Page Object Model
│   │   │   │   ├── BasePage.java
│   │   │   │   ├── LoginPage.java
│   │   │   │   ├── RegisterPage.java
│   │   │   │   ├── HomePage.java
│   │   │   │   ├── ProductDetailPage.java
│   │   │   │   ├── CartPage.java
│   │   │   │   └── SellerProductPage.java
│   │   │   ├── listeners/
│   │   │   │   ├── TestListener.java          # TestNG listener
│   │   │   │   └── ExtentReportListener.java  # ExtentReports listener
│   │   │   └── utils/
│   │   │       ├── WaitUtils.java
│   │   │       ├── ScreenshotUtils.java
│   │   │       ├── LoginHelper.java
│   │   │       └── TestDataUtils.java
│   │   └── test/java/com/ecommerce/tests/
│   │       ├── BaseTest.java              # Base test class
│   │       ├── LoginTest.java             # Login test cases
│   │       └── CartTest.java              # Cart test cases
│   ├── allure-results/                    # Allure report data
│   ├── test-output/                       # TestNG output
│   ├── apps/                              # APK/IPA files
│   ├── run_tests.bat                      # Chạy tests (Windows)
│   ├── run_with_allure.bat                # Tests + Allure Report
│   ├── start_appium.bat                   # Khởi động Appium
│   └── TestCase_Design_Document.csv       # Test case design
│
└── README.md                          # 📖 File này
```

---

## 🔌 API Endpoints

### Xác thực (`/auth`)
| Method | Endpoint               | Mô tả                    |
| ------ | ---------------------- | ------------------------- |
| POST   | `/auth/register`       | Đăng ký tài khoản        |
| POST   | `/auth/login`          | Đăng nhập                 |
| POST   | `/auth/verify-otp`     | Xác thực OTP             |
| POST   | `/auth/refresh-token`  | Làm mới token            |

### Người dùng (`/users`)
| Method | Endpoint               | Mô tả                    |
| ------ | ---------------------- | ------------------------- |
| GET    | `/users/me`            | Thông tin cá nhân         |
| PUT    | `/users/me`            | Cập nhật hồ sơ           |

### Sản phẩm (`/products`)
| Method | Endpoint               | Mô tả                    |
| ------ | ---------------------- | ------------------------- |
| GET    | `/products`            | Danh sách sản phẩm       |
| GET    | `/products/:id`        | Chi tiết sản phẩm        |
| POST   | `/products`            | Tạo sản phẩm (Seller)    |
| PUT    | `/products/:id`        | Cập nhật sản phẩm        |
| DELETE | `/products/:id`        | Xóa sản phẩm            |

### Giỏ hàng (`/cart`, `/cart-items`)
| Method | Endpoint               | Mô tả                    |
| ------ | ---------------------- | ------------------------- |
| GET    | `/cart`                | Xem giỏ hàng             |
| POST   | `/cart-items`          | Thêm sản phẩm vào giỏ   |
| PUT    | `/cart-items/:id`      | Cập nhật số lượng        |
| DELETE | `/cart-items/:id`      | Xóa khỏi giỏ hàng       |

### Đơn hàng (`/orders`)
| Method | Endpoint               | Mô tả                    |
| ------ | ---------------------- | ------------------------- |
| GET    | `/orders`              | Danh sách đơn hàng       |
| POST   | `/orders`              | Tạo đơn hàng             |
| PUT    | `/orders/:id`          | Cập nhật trạng thái      |

### Các module khác
| Prefix              | Mô tả                          |
| -------------------- | ------------------------------- |
| `/stores`            | Quản lý cửa hàng               |
| `/categories`        | Danh mục sản phẩm              |
| `/reviews`           | Đánh giá sản phẩm              |
| `/discounts`         | Mã giảm giá                    |
| `/wishlist`          | Danh sách yêu thích            |
| `/addresses`         | Quản lý địa chỉ                |
| `/notifications`     | Thông báo                       |
| `/payment/vnpay`     | Thanh toán VNPay                |
| `/wallet`            | Ví điện tử                     |
| `/conversations`     | Chat realtime                   |
| `/returns`           | Trả hàng / hoàn tiền           |
| `/shipping`          | Vận chuyển                      |
| `/shipper`           | Quản lý shipper                 |
| `/banners`           | Quản lý banner                  |
| `/analytics`         | Thống kê / Phân tích            |

---

## 👥 Vai trò người dùng

| Vai trò      | Mô tả                                                            |
| ------------ | ----------------------------------------------------------------- |
| **USER**     | Khách hàng — Duyệt sản phẩm, mua hàng, đặt đơn, đánh giá, chat |
| **SELLER**   | Người bán — Quản lý cửa hàng, sản phẩm (CRUD), đơn hàng, thống kê |
| **ADMIN**    | Quản trị — Quản lý toàn bộ hệ thống, người dùng, danh mục, banner |
| **SHIPPER**  | Giao hàng — Nhận đơn, cập nhật trạng thái giao hàng               |

---

## ✨ Tính năng chính

### 🔐 Xác thực & Bảo mật
- Đăng ký / Đăng nhập với email & mật khẩu
- Xác thực OTP qua email (SendGrid)
- JWT Access Token & Refresh Token
- Mã hóa mật khẩu (bcrypt)
- Rate limiting chống brute-force
- Helmet security headers
- CORS configuration

### 🛍 Mua sắm
- Duyệt sản phẩm theo danh mục
- Tìm kiếm sản phẩm
- Chi tiết sản phẩm (biến thể, đánh giá)
- Giỏ hàng (thêm, sửa, xóa)
- Danh sách yêu thích (Wishlist)
- Mã giảm giá (Discount)
- Banner quảng cáo

### 💰 Thanh toán
- Thanh toán qua VNPay (WebView tích hợp)
- Ví điện tử (nạp tiền, thanh toán)
- Theo dõi lịch sử giao dịch

### 📦 Quản lý đơn hàng
- Đặt hàng, theo dõi trạng thái
- Quản lý đơn hàng (Seller & Admin)
- Trả hàng / hoàn tiền
- Giao hàng (Shipper)
- Email thông báo đơn hàng

### 💬 Chat & Thông báo
- Chat realtime (Socket.io)
- Thông báo đẩy (notifications)
- Quản lý hội thoại

### 🏪 Seller Dashboard
- Quản lý cửa hàng
- CRUD sản phẩm & biến thể
- Thống kê doanh thu (Analytics)
- Quản lý đơn hàng

### 🌐 Khác
- Đa ngôn ngữ (i18n)
- Quản lý địa chỉ giao hàng (bản đồ)
- Admin Panel (Web)
- Upload ảnh lên Cloudinary
- Reservation scheduler (giữ hàng tạm)

---

## 🧪 Kiểm thử tự động

### Phương pháp
Dự án sử dụng **Appium** kết hợp **Page Object Model (POM)** để kiểm thử tự động ứng dụng mobile trên cả Android và iOS.

### Các module kiểm thử

| Module             | File Test            | Số test case | Mô tả                                     |
| ------------------ | -------------------- | ------------ | ------------------------------------------ |
| **Authentication** | `LoginTest.java`     | 10+          | Đăng nhập (hợp lệ, sai thông tin, validation) |
| **Cart**           | `CartTest.java`      | 10+          | Giỏ hàng (thêm, sửa, xóa, áp mã giảm giá)  |
| **Product CRUD**   | `ProductCRUDTest.java`| 10+         | Tạo, đọc, sửa, xóa sản phẩm (Seller)       |

### Test Suite Configuration

| File XML                | Mô tả                              |
| ----------------------- | ----------------------------------- |
| `testng.xml`            | Full test suite (Android + iOS)     |
| `testng-android.xml`    | Chỉ chạy tests Android             |
| `testng-ios.xml`        | Chỉ chạy tests iOS                 |
| `testng-cart.xml`       | Chỉ chạy Cart tests                |
| `testng-selected.xml`   | Test cases được chọn                |

### Báo cáo
- **Allure Report** — Báo cáo chi tiết với screenshot, steps, severity
- **ExtentReports** — Báo cáo HTML tổng quan
- **TestNG Report** — Output mặc định TestNG

### Chạy kiểm thử

```bash
# Toàn bộ test suite
cd appium-ecommerce-test
mvn clean test

# Chỉ Android
mvn clean test -Pandroid

# Chỉ iOS
mvn clean test -Pios

# Chạy test suite cụ thể
mvn test -DsuiteXmlFile=testng-cart.xml

# Tạo Allure Report
mvn allure:serve
```

---

## 🔧 Biến môi trường

Tạo file `.env` trong thư mục `Ecom_backend/` với các biến sau:

```env
# Server
PORT=8080
NODE_ENV=development

# MongoDB
MONGODB_URI=mongodb://localhost:27017/ecommerce

# JWT
JWT_ACCESS_SECRET=your_access_secret_key
JWT_REFRESH_SECRET=your_refresh_secret_key
JWT_ACCESS_EXPIRES=15m
JWT_REFRESH_EXPIRES=7d

# SendGrid (Email)
SENDGRID_API_KEY=your_sendgrid_api_key
SENDGRID_FROM_EMAIL=noreply@yourdomain.com
SENDGRID_FROM_NAME=Ecommerce App

# Cloudinary (Image upload)
CLOUDINARY_CLOUD_NAME=your_cloud_name
CLOUDINARY_API_KEY=your_api_key
CLOUDINARY_API_SECRET=your_api_secret

# VNPay (Payment)
VNP_TMNCODE=your_vnpay_tmncode
VNP_HASHSECRET=your_vnpay_hashsecret
VNP_URL=https://sandbox.vnpayment.vn/paymentv2/vnappcreate
VNP_RETURNURL=http://localhost:8080/payment/vnpay/return

# Frontend
FRONTEND_PAYMENT_REDIRECT_URL=ecomapp://payment-result
```

---

## 🤝 Đóng góp

1. Fork dự án
2. Tạo branch tính năng (`git checkout -b feature/tinh-nang-moi`)
3. Commit thay đổi (`git commit -m "Thêm tính năng mới"`)
4. Push lên branch (`git push origin feature/tinh-nang-moi`)
5. Tạo Pull Request

---

## 📄 License

Dự án này được phát triển phục vụ mục đích học tập và đồ án.

---

<p align="center">
  <b>Ecommerce App</b> — Flutter • Node.js • MongoDB • Appium Testing
</p>
