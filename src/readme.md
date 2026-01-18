# Hotel Reservation System (Java + PostgreSQL)

## 📌 Project Description
This project is a simple **Hotel Reservation System** developed using **Java (JDBC)** and **PostgreSQL**.
It demonstrates basic database connectivity and CRUD operations.

The system allows managing:
- Hotel rooms
- Guests
- Bookings

---

## 🛠 Technologies Used
- Java (JDK 17+)
- PostgreSQL
- JDBC
- IntelliJ IDEA

---

## 🗂 Project Structure
src/
---
├─ db/ 
---
│ └─ DatabaseConnection.java
---
├─ model/
---
│ ├─ Room.java
---
│ ├─ Guest.java
---
│ └─ Booking.java
---
├─ dao/
---
│ ├─ RoomDAO.java
---
│ ├─ GuestDAO.java
---
│ └─ BookingDAO.java
---
└─ Main.java
---

---

## 🧩 Database Tables
- **Room** (room_number, room_type, price_per_night, is_available)
- **Guest** (first_name, last_name, phone, email)
- **Booking** (guest_id, room_id, check_in, check_out)

---

## 🔄 Implemented Features
- Connect Java application to PostgreSQL database
- Create records (INSERT)
- Read data (SELECT)
- Delete records (DELETE)
- Work with relational tables using foreign keys

---

## ▶️ How to Run
1. Create PostgreSQL database `hotel_db`
2. Create tables using SQL scripts
3. Configure database credentials in `DatabaseConnection.java`
4. Run `Main.java`

---

## 🎓 Academic Purpose
This project was created as **Assignment 3 – Project Milestone 1**
to demonstrate:
- Database schema design
- JDBC connection
- CRUD operations in Java

---

## 👨‍💻 Author
Askar Jaksylikov
