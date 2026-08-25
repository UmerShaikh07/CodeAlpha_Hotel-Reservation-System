 CodeAlpha Hotel — Reservation Management System

A desktop-based **Hotel Reservation Management System** built with **Java Swing**. The application provides a clean graphical interface for managing hotel rooms, guest reservations, payments, booking details, cancellations, and room availability.

## ✨ Features

* 🏨 Hotel reservation dashboard
* 👤 Guest name and phone number management
* 🛏️ Room category selection:

  * Standard
  * Deluxe
  * Suite
* 🔎 Search available rooms
* 📅 Check-in and check-out date validation
* 💰 Automatic total price calculation
* 💳 Multiple payment methods:

  * Cash
  * Credit Card
  * Debit Card
  * JazzCash
  * Easypaisa
  * Bank Transfer
* 🆔 Automatic booking ID generation
* 📋 View booking details
* ❌ Cancel reservations
* 📊 Available, booked, and total room statistics
* 🔄 Refresh room availability
* 💾 File I/O for reservation management
* 🧱 Object-Oriented Programming (OOP) design
* 🖥️ Java Swing graphical user interface

## 🛠️ Technologies Used

* **Java**
* **Java Swing**
* **OOP (Object-Oriented Programming)**
* **File I/O**
* **Java Time API**
* **Collections Framework**
* **GridBagLayout / BorderLayout / GridLayout**

## 📁 Project Structure

```text
HotelBooking/
│
├── src/
│   └── hotelbooking/
│       ├── HotelBookingGUI.java
│       ├── HotelManager.java
│       ├── Booking.java
│       └── Room.java
│
├── data/
│   └── bookings.txt
│
└── README.md
```

> The exact file structure may vary depending on your IDE/project setup.

## 🚀 Getting Started

### Prerequisites

Make sure you have:

* **Java JDK 8 or later**
* IntelliJ IDEA, Eclipse, NetBeans, or another Java IDE

### Run the Project

1. Clone the repository:

```bash
git clone https://github.com/your-username/your-repository.git
```

2. Open the project in your preferred Java IDE.

3. Make sure all Java classes are inside the same package:

```java
package hotelbooking;
```

4. Run:

```text
HotelBookingGUI.java
```

5. The Hotel Reservation Management System will open.

## 📝 How to Use

### 1. Create a Reservation

Enter:

* Guest Name
* Phone Number
* Room Category
* Room Number
* Check-in Date
* Check-out Date
* Payment Method

The system automatically calculates the total reservation amount.

### 2. Confirm Booking

Click **CONFIRM RESERVATION**.

The system displays a confirmation dialog containing the guest, room, dates, payment method, number of nights, and total amount.

After confirmation, a unique **Booking ID** is generated.

### 3. View Booking

Enter the Booking ID and click **VIEW** to display complete reservation details.

### 4. Cancel Booking

Enter the Booking ID and click **CANCEL**. After confirmation, the reservation is cancelled and the room becomes available again.

### 5. Refresh Availability

Use the **REFRESH** option to update available rooms and dashboard statistics.

## 📅 Date Format

Dates must be entered using:

```text
YYYY-MM-DD
```

Example:

```text
2026-08-25
```

The system checks that the check-out date occurs after the check-in date.

## 💰 Price Calculation

The total amount is calculated using:

```text
Total Amount = Room Price × Number of Nights
```

For example:

```text
Room Price = Rs. 5,000/night
Nights = 3

Total = Rs. 15,000
```

## 🎯 OOP Concepts Demonstrated

This project demonstrates several core Java programming concepts:

* Classes and Objects
* Encapsulation
* Methods
* Constructors
* Collections
* Exception Handling
* Event Handling
* Separation of responsibilities
* File I/O
* Java Swing GUI development

## 🖥️ User Interface

The application uses a modern olive-green and cream color theme with:

* Sidebar navigation
* Reservation dashboard
* Room availability statistics
* Reservation form
* Booking details panel
* Confirmation dialogs
* Status messages

## 🔮 Future Improvements

Possible future enhancements include:

* Database integration using MySQL
* User authentication and admin login
* Customer search by phone number
* Check-in/check-out management
* Room management interface
* Invoice generation
* PDF receipt generation
* Booking history
* Advanced reporting
* Improved date picker
* Role-based access control

## 👨‍💻 Author

Umer Shaikh

Developed as a Java-based Hotel Reservation Management System project.

## 📄 License

This project is created for educational and learning purposes. You are free to modify and improve it for your own projects.

---

⭐ **If you find this project useful, consider giving the repository a star!**
