# Hotel Booking Management System

A Java-based console application for managing hotel room bookings. This project was developed as an internship task for **[SyntecxHub](https://www.linkedin.com/company/syntecxhub/)**.

## Overview

The Hotel Booking Management System provides a straightforward, text-based interface to manage hotel rooms and handle reservations. It maintains an up-to-date registry of rooms and their availability status, ensuring seamless booking operations.

## Features & Use Cases

The application handles the following operations and edge cases:

1. **Book a Room**
   - Book a room by its assigned number.
   - **Validation**: Checks if the room actually exists in the system.
   - **Validation**: Verifies that the room is currently available before confirming the reservation.
   - Outputs a success message or an appropriate error ("Room is not available (Already booked)", "This room number doesn't exist").

2. **Cancel Booking**
   - Cancel an active booking and make the room available again.
   - **Validation**: Confirms that the room is registered.
   - **Validation**: Checks if the room is indeed booked (unavailable) before canceling.
   - Outputs success or failure messages correctly.

3. **Show Available Rooms**
   - Displays all rooms currently available for booking.
   - Provides details about the room number, the number of beds, and availability.
   - **Edge Case**: If there are no rooms added yet, it displays "No rooms yet".
   - **Edge Case**: If all rooms are booked, it notifies the user: "No available rooms right now!".

4. **Create Room**
   - Allows an administrator (or user) to add new rooms to the system by specifying the room number and the number of beds.
   - **Validation**: Prevents adding a room with an already existing room number.

5. **Error and Input Handling**
   - **Input Mismatch Validation**: If the user inputs a character instead of a number, the system catches the `InputMismatchException` and prompts: "Enter a valid number", preventing the program from crashing.
   - **Menu Validation**: Any unsupported menu option chosen alerts the user to choose from the provided numbers only.

## Technologies Used
- **Java**: Core programming logic.
- **Java Collections (ArrayList)**: To store and manage the room registry.
- **Java Streams**: For efficient filtering and searching of rooms.

## Getting Started

1. Clone the repository:
   ```bash
   git clone https://github.com/R00t105/Syntecxhub_Hotel_Booking_Management_System.git
   ```
2. Navigate to the project directory and compile the Java files.
3. Run the `HotelBookingManagementSystem` main class.

---
*Created as part of an internship task for [SyntecxHub](https://www.linkedin.com/company/syntecxhub/).*
