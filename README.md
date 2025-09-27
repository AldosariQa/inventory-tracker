# 📦 Inventory Tracker - Full Stack Application

A comprehensive inventory management system built with modern technologies, demonstrating full-stack development skills with microservices architecture, containerization, and cross-platform mobile development.

![Tech Stack](https://img.shields.io/badge/Java-Spring%20Boot-green) ![Frontend](https://img.shields.io/badge/Frontend-Thymeleaf%20+%20Bootstrap-blue) ![Mobile](https://img.shields.io/badge/Mobile-Flutter-02569B) ![Database](https://img.shields.io/badge/Database-MySQL-orange) ![Docker](https://img.shields.io/badge/Deployment-Docker-2496ED)

## 🚀 Live Demo

- **Web Application**: http://localhost:8081 (after setup)
- **Backend API**: http://localhost:8080/api/items
- **Mobile App**: iOS Simulator (Flutter)

## ✨ Features

### ✅ Implemented Features

#### Backend (Spring Boot)
- **RESTful API** with full CRUD operations
- **Database Integration** with JPA/Hibernate
- **Cross-Origin Resource Sharing** (CORS) enabled for mobile app
- **Search Functionality** - Find items by name (case-insensitive)
- **Stock Management** - Adjust inventory levels with +/- operations  
- **Low Stock Alerts** - Filter items below threshold
- **Data Validation** and error handling

#### Web Frontend (Thymeleaf + Bootstrap)
- **Modern Responsive UI** with Bootstrap 5
- **Real-time Inventory Display** with status badges
- **Add New Items** with comprehensive form (name, quantity, description, price)
- **Search & Filter** - Find items or view low stock
- **Quick Stock Adjustment** - +1/-1 buttons for each item
- **Delete Items** with confirmation
- **Item Counter** showing total inventory count
- **Professional Dashboard** layout

#### Mobile App (Flutter)
- **Native iOS Application**
- **Pull-to-Refresh** functionality
- **Real-time Sync** with backend API
- **Add Items** with multi-field form
- **Stock Management** - increment/decrement buttons
- **Delete Items** with confirmation dialogs
- **Visual Stock Indicators** - color-coded badges for low stock
- **Empty State Handling** with call-to-action
- **Error Handling** with user-friendly messages


### 🔄 Thinking of adding (UI Present, Backend Ready)

- **Edit Item Functionality** - Update existing items (button present, modal needed)
- **Advanced Search Filters** - Filter by price range, category
- **Bulk Operations** - Multi-select and batch actions
- **Export/Import** - CSV download and upload
- **User Authentication** - Login/logout system
- **Item Categories** - Organize inventory by type
- **Stock Movement History** - Track all inventory changes
- **Reporting Dashboard** - Analytics and charts

## 🏗️ Architecture

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   Flutter iOS   │    │  Web Frontend   │    │   Backend API   │
│   Port: N/A     │    │   Port: 8081    │    │   Port: 8080    │
└─────────────────┘    └─────────────────┘    └─────────────────┘
         │                       │                       │
         └───────────────────────┼───────────────────────┘
                                 │
                    ┌─────────────────┐
                    │   MySQL DB      │
                    │   Port: 3306    │
                    └─────────────────┘
```

## 🛠️ System Requirements

### For Running the Application
- **Docker Desktop** (latest version)
- **Docker Compose** v3.8+
- **macOS, Windows, or Linux**
- **4GB RAM minimum** (8GB recommended)
- **2GB free disk space**

### For Development
- **Java 17** (for backend development)
- **Maven 3.6+** (for building)
- **IntelliJ IDEA** or **VS Code** (recommended IDEs)
- **Flutter SDK** (for mobile development)
- **Xcode** (for iOS development - macOS only)

## 🚀 How to run

### Option 1: Docker Only (Recommended)

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd inventory-tracker
   ```

2. **Create environment file**
   ```bash
   echo "DB_PASSWORD=secure_password123" > .env
   ```

3. **Launch the application**
   ```bash
   docker-compose up -d
   ```

4. **Access the applications**
   - Web Interface: http://localhost:8081
   - API Endpoints: http://localhost:8080/api/items
   - API Health Check: http://localhost:8080/health

5. **Stop when done**
   ```bash
   docker-compose down
   ```

### Option 2: With Mobile App

1. **Follow steps 1-3 above**

2. **Install Flutter** (if not installed)
   - Follow: https://flutter.dev/docs/get-started/install

3. **Get your computer's IP address**
   ```bash
   ifconfig | grep "inet " | grep -v 127.0.0.1 | head -1 | awk '{print $2}'
   ```

4. **Update Flutter configuration**
   - Edit `main.dart` line 25
   - Replace `YOUR_MAC_IP` with the IP from step 3

5. **Run iOS Simulator**
   ```bash
   cd flutter_project_directory
   flutter run
   ```




### Sample Data Creation
The application starts with an empty database. Add sample items through:

1. **Web Interface**: Use the "Add New Item" form
2. **Mobile App**: Tap the + button
3. **API directly**: 
   ```bash
   curl -X POST http://localhost:8080/api/items \
   -H "Content-Type: application/json" \
   -d '{"name":"Sample Item","quantity":50,"description":"Test product","price":19.99}'
   ```



## 🔧 Development Setup

### Backend Development
```bash
cd backend
mvn spring-boot:run
```

### Web Frontend Development  
```bash
cd web
mvn spring-boot:run
```

### Database Access
- **Host**: localhost:3306
- **Database**: inventory
- **Username**: root
- **Password**: (from .env file)

## 📊 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/items` | Get all items |
| POST | `/api/items` | Create new item |
| GET | `/api/items/{id}` | Get specific item |
| PUT | `/api/items/{id}` | Update item |
| DELETE | `/api/items/{id}` | Delete item |
| POST | `/api/items/{id}/adjust-stock` | Adjust stock level |
| GET | `/api/items/search?name={query}` | Search items |
| GET | `/api/items/low-stock?threshold={num}` | Get low stock items |

