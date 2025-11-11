# TP-Exchange: E-Commerce Platform with Currency Conversion

[![Java](https://img.shields.io/badge/Java-17-red.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.6-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue.svg)](https://www.mysql.com/)
[![Maven](https://img.shields.io/badge/Maven-3.6+-yellow.svg)](https://maven.apache.org/)

> **Language**: [🇺🇸 English](README.md) | [🇫🇷 Français](README_FR.md)

## 📋 Table of Contents

- [What This Project Does](#what-this-project-does)
- [How It Works](#how-it-works)
- [Project Results](#project-results)
- [Technologies Used](#technologies-used)
- [Setup and Installation](#setup-and-installation)
- [Testing the System](#testing-the-system)
- [API Endpoints](#api-endpoints)
- [Learning Outcomes](#learning-outcomes)

## 🎯 What This Project Does

**TP-Exchange** is an e-commerce system that allows users to:

1. **Manage Products** - Add and view products with prices in EUR
2. **Make Purchases** - Buy products with automatic currency conversion
3. **Get Real-Time Exchange Rates** - Convert prices to USD, MAD, or other currencies
4. **Track Orders** - View purchase history and details

### Real-World Problem Solved
Imagine you're running an international e-commerce store. Products are priced in EUR, but customers want to see prices in their local currency (USD, MAD, etc.). This system automatically converts prices using live exchange rates when customers make purchases.

### Key Results Achieved

✅ **Two independent services** that can run separately  
✅ **Automatic currency conversion** using real exchange rates  
✅ **Service communication** - Purchase service talks to Product service  
✅ **Database separation** - Each service has its own database  
✅ **RESTful APIs** - Standard web service endpoints

## 🔄 How It Works

### Simple Process Flow

```mermaid
graph LR
    A[User wants to buy a product] --> B[Request sent to Purchase Service]
    B --> C[Get product price from Product Service]
    C --> D[Convert EUR price to requested currency]
    D --> E[Calculate total amount]
    E --> F[Save purchase record]
    F --> G[Return confirmation to user]
    
    style A fill:#e3f2fd
    style G fill:#e8f5e8
```

### Step-by-Step Process

1. **Customer makes a purchase request** specifying:
   - Product ID they want to buy
   - Quantity needed
   - Preferred currency (USD, MAD, etc.)

2. **Purchase Service (msAchat) processes the request**:
   - Calls Product Service to get the product details and EUR price
   - Calls external currency API to get current exchange rates
   - Calculates the total price in the requested currency

3. **System saves the purchase** and returns confirmation

### Example Scenario
```
📦 Product: "Gaming Laptop" costs 1000 EUR
💰 Customer wants to pay in USD
🔄 System converts: 1000 EUR = 1080 USD (using live rates)
✅ Purchase saved with USD amount
```

## � Project Results

### What Was Built

#### 🏪 **Product Service (msProduct)**
- **Purpose**: Manages the product catalog
- **Port**: 8080
- **Database**: productsDB
- **What it does**: 
  - Store product information (name, category, price in EUR)
  - Provide product details to other services
  - Handle product creation and retrieval

**Key Files Created**:
- `Product.java` - Product data model
- `ProductController.java` - REST API endpoints
- `ProductService.java` - Business logic

#### 💰 **Purchase Service (msAchat)**
- **Purpose**: Handles customer purchases with currency conversion
- **Port**: 8081  
- **Database**: achatsDB
- **What it does**:
  - Process purchase requests
  - Get product prices from Product Service
  - Convert EUR prices to customer's preferred currency
  - Save purchase records

**Key Files Created**:
- `Achat.java` - Purchase data model
- `AchatController.java` - REST API endpoints  
- `AchatServiceImp.java` - Business logic + service calls
- `CurrencyService.java` - External API integration

### Successful Integrations

✅ **Database Integration**: Both services connect to MySQL databases  
✅ **Service Communication**: msAchat successfully calls msProduct  
✅ **External API**: Real exchange rates from exchangerate-api.com  
✅ **Currency Conversion**: EUR → USD, MAD, etc.  
✅ **Data Mapping**: DTOs properly map to database entities  

### Measurable Outcomes

| Feature | Status | Evidence |
|---------|--------|----------|
| Product Management | ✅ Working | Can add/retrieve products via API |
| Purchase Processing | ✅ Working | Can create purchases with currency conversion |
| Service Communication | ✅ Working | msAchat calls msProduct successfully |
| Currency Conversion | ✅ Working | Live exchange rates integrated |
| Data Persistence | ✅ Working | All data saved to MySQL |

## �️ Technologies Used

| Technology | Purpose | Why We Used It |
|------------|---------|----------------|
| **Java 17** | Programming Language | Modern, stable version with latest features |
| **Spring Boot 3.5.6** | Framework | Easy setup, built-in features for web services |
| **MySQL** | Database | Reliable, widely-used database system |
| **Maven** | Build Tool | Manages dependencies and builds the project |
| **MapStruct** | Data Mapping | Converts between different data formats automatically |
| **RestTemplate** | Service Communication | Allows services to call each other via HTTP |
| **ExchangeRate-API** | Currency Data | Provides real-time exchange rates |

### Architecture Pattern Used
**Microservices** - Each service is independent and can be developed, deployed, and scaled separately.

## � Setup and Installation

### Prerequisites
- Java 17 or higher
- MySQL database
- Maven (comes with most Java IDEs)
- Internet connection (for currency API)

### Quick Setup Steps

1. **Clone the project**
```bash
git clone https://github.com/Jalilaa-cpu/TP-Exchange-Microservices-Based-E-Commerce-Platform.git
cd TP-Exchange-Microservices-Based-E-Commerce-Platform
```

2. **Create MySQL databases**
```sql
CREATE DATABASE productsDB;
CREATE DATABASE achatsDB;
```

3. **Update database passwords** (if needed)
- Edit `msProduct/src/main/resources/application.properties`
- Edit `msAchat/src/main/resources/application.properties`
- Change the `spring.datasource.password` value

4. **Start the services**

**Terminal 1 (Product Service):**
```bash
cd msProduct
mvn spring-boot:run
```

**Terminal 2 (Purchase Service):**
```bash
cd msAchat
mvn spring-boot:run
```

### Verify Setup
- Product Service: http://localhost:8080
- Purchase Service: http://localhost:8081

## 🧪 Testing the System

### Complete Test Scenario

**Step 1: Add a Product**
```bash
curl -X POST http://localhost:8080/api/products/add \
  -H "Content-Type: application/json" \
  -d '{
    "productName": "Gaming Laptop",
    "category": "Electronics",
    "price": 1200.00
  }'
```
**Expected Result**: Product created with ID 1

**Step 2: Make a Purchase (EUR to USD)**
```bash
curl -X POST http://localhost:8081/api/achats/add \
  -H "Content-Type: application/json" \
  -d '{
    "productId": 1,
    "quantity": 1,
    "currency": "USD"
  }'
```
**Expected Result**: Purchase created with converted USD price

**Step 3: View the Purchase**
```bash
curl http://localhost:8081/api/achats/1
```
**Expected Result**: Purchase details with USD total

### What Happens During Testing

1. **Service Communication Test**: msAchat calls msProduct ✅
2. **Currency Conversion Test**: EUR price converted to USD ✅
3. **Database Storage Test**: Purchase saved successfully ✅
4. **API Response Test**: Proper JSON returned ✅

### Quick Verification
- Check MySQL databases for saved data
- Verify both services respond to health checks
- Test different currencies (USD, MAD, GBP)

## 📚 API Endpoints

### Product Service (Port 8080)

| Method | Endpoint | Purpose | Example |
|--------|----------|---------|---------|
| POST | `/api/products/add` | Add new product | Add "Gaming Laptop" for 1200 EUR |
| GET | `/api/products/{id}` | Get product details | Get product with ID 1 |

### Purchase Service (Port 8081)

| Method | Endpoint | Purpose | Example |
|--------|----------|---------|---------|
| POST | `/api/achats/add` | Create purchase | Buy product 1, quantity 2, in USD |
| GET | `/api/achats/{id}` | Get purchase details | View purchase with ID 1 |
| GET | `/api/achats/achats` | Get all purchases | List all customer purchases |

### Request/Response Examples

**Add Product Request:**
```json
{
    "productName": "Gaming Mouse",
    "category": "Electronics",
    "price": 89.99
}
```

**Purchase Request:**
```json
{
    "productId": 1,
    "quantity": 2,
    "currency": "USD"
}
```

**Purchase Response:**
```json
{
    "id": 1,
    "productId": 1,
    "quantity": 2,
    "originalPrice": 89.99,
    "currency": "USD",
    "convertedPrice": 97.19,
    "totalAmount": 194.38
}
```

## 🎓 Learning Outcomes

### Technical Skills Demonstrated

#### **Backend Development**
- ✅ Built REST APIs using Spring Boot
- ✅ Implemented service-to-service communication
- ✅ Integrated external APIs for real-time data
- ✅ Used proper HTTP methods and status codes

#### **Database Management**  
- ✅ Designed database schema for two services
- ✅ Used JPA for object-relational mapping
- ✅ Implemented repository pattern for data access
- ✅ Managed database transactions

#### **Architecture Patterns**
- ✅ Implemented microservices architecture
- ✅ Applied separation of concerns principle
- ✅ Used DTO pattern for clean API contracts
- ✅ Demonstrated loose coupling between services

#### **External Integration**
- ✅ Consumed third-party REST APIs
- ✅ Handled real-time currency conversion
- ✅ Managed API responses and error handling
- ✅ Implemented proper service configuration

### Project Challenges Solved

1. **Service Communication**: How to make one service call another safely
2. **Data Consistency**: Ensuring data integrity across multiple databases  
3. **External Dependencies**: Handling external API failures gracefully
4. **Currency Conversion**: Real-time calculation with live exchange rates
5. **Configuration Management**: Setting up multiple services with different ports/databases

### Industry-Relevant Skills

- **Microservices Development** - Essential for modern applications
- **API Integration** - Critical for system interoperability  
- **Database Design** - Fundamental for data management
- **Service Communication** - Key for distributed systems
- **Error Handling** - Important for production systems

---

## � Support & Contact

**Questions about the project?**
- Review the setup steps carefully
- Check that both MySQL databases are created
- Ensure both services are running on correct ports
- Verify internet connection for currency API

**For academic inquiries:**
- This project demonstrates practical application of Spring Boot concepts
- Shows real-world implementation of microservices communication
- Provides hands-on experience with external API integration

---

*This project was developed as part of academic coursework to demonstrate practical understanding of modern Java backend development, microservices architecture, and system integration.*