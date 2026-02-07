# Electricity Bill Management System

A comprehensive Java-based electricity bill management system demonstrating **Object-Oriented Programming (OOP)** concepts with a user-friendly GUI interface.

## 🎯 Features

### Core Functionality
- **Dashboard & Analytics**: Visual charts showing revenue trends, customer distribution, and payment status
- **Customer Management**: Add, update, delete, and view customers (Residential & Commercial)
- **Bill Generation**: Generate bills with automatic calculation based on customer type
- **Bill Viewing**: Search and view all bills with detailed information
- **Payment Recording**: Record payments with receipt generation
- **Reporting**: Revenue trend analysis with monthly breakdowns
- **Data Persistence**: Automatic file-based data storage (no database required)

### OOP Concepts Demonstrated
- **Encapsulation**: Private fields with getter/setter methods
- **Inheritance**: Customer hierarchy (Customer → ResidentialCustomer, CommercialCustomer)
- **Polymorphism**: Different billing calculations based on customer type
- **Abstraction**: Abstract Customer class with abstract methods

## 💡 Billing Logic

### Residential Customers (Tiered Pricing)
- **0-100 units**: ₹5 per unit
- **101-200 units**: ₹7 per unit
- **201-500 units**: ₹10 per unit
- **Above 500 units**: ₹12 per unit

### Commercial Customers
- **Flat rate**: ₹15 per unit
- **Fixed demand charge**: ₹500

## 🚀 How to Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Terminal/Command Prompt

### On macOS/Linux:
```bash
chmod +x run.sh
./run.sh
```

### On Windows:
```
run.bat
```

### Manual Compilation:
```bash
# Create directories
mkdir -p bin data

# Compile
javac -d bin src/models/*.java src/services/*.java src/gui/*.java src/Main.java

# Run
java -cp bin Main
```

## 📁 Project Structure

```
Electricity bill Management system/
├── src/
│   ├── models/
│   │   ├── Customer.java              # Abstract base class
│   │   ├── ResidentialCustomer.java   # Residential customer implementation
│   │   ├── CommercialCustomer.java    # Commercial customer implementation
│   │   └── ElectricityBill.java       # Bill entity class
│   ├── services/
│   │   ├── BillCalculator.java        # Bill calculation service
│   │   └── DataManager.java           # Data persistence service
│   ├── gui/
│   │   ├── MainWindow.java            # Main application window
│   │   ├── CustomerPanel.java         # Customer management UI
│   │   ├── BillGenerationPanel.java   # Bill generation UI
│   │   ├── BillViewPanel.java         # Bill viewing UI
│   │   └── PaymentPanel.java          # Payment recording UI
│   └── Main.java                      # Application entry point
├── bin/                               # Compiled classes (auto-generated)
├── data/                              # Data storage (auto-generated)
│   ├── customers.dat
│   └── bills.dat
├── run.sh                             # Run script for macOS/Linux
└── run.bat                            # Run script for Windows
```

## 🎨 User Interface

The application features a clean, tabbed interface with:
- **Dashboard Tab**: Visual analytics with revenue charts, customer distribution, and payment status
- **Customers Tab**: Add, update, delete, and view customer information
- **Generate Bill Tab**: Create new bills with automatic calculations
- **View Bills Tab**: Search and view all bills
- **Payments Tab**: Record payments and view unpaid bills

## 💾 Data Storage

- Uses Java serialization for simple file-based storage
- No database setup required
- Data automatically saved to `data/customers.dat` and `data/bills.dat`
- Data persists between application sessions

## 📝 Usage Guide

### 1. Adding a Customer
1. Go to the **Customers** tab
2. Fill in customer details (ID, Name, Address, Phone, Email, Meter Number)
3. Select customer type (Residential or Commercial)
4. Click **Add Customer**

### 2. Generating a Bill
1. Go to the **Generate Bill** tab
2. Select a customer from the dropdown
3. Enter billing month (YYYY-MM format)
4. Enter previous and current meter readings
5. Preview the bill calculation
6. Click **Generate Bill** to save

### 3. Viewing Bills
1. Go to the **View Bills** tab
2. View all bills or search by Bill ID, Customer ID, Name, or Month
3. Select a bill and click **View Selected Bill Details**

### 4. Recording Payments
1. Go to the **Payments** tab
2. View all unpaid bills
3. Select a bill and click **Record Payment**
4. Confirm the payment to update the bill status

## 🎓 Learning Objectives

This project demonstrates:
- Clean code architecture
- Object-oriented design principles
- Java Swing GUI development
- File I/O and serialization
- Event-driven programming
- Input validation and error handling

## 🔒 Note

This is an educational project demonstrating OOP concepts. For production use, consider:
- Database integration (MySQL, PostgreSQL)
- User authentication
- Advanced reporting features
- Print functionality
- Backup and recovery mechanisms

---

**Developed as an educational project to demonstrate Object-Oriented Programming concepts in Java.**
