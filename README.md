# Event Manager - Event and Ticketing Management System

This is a mini ticket sales management system for a convention center, developed as a practical and original project in Java. The main objective was to consolidate core concepts of Object-Oriented Programming (OOP), dynamic list management, and the structured use of enumerations.

## Applied Technical Concepts

* **Object Composition:** The main entity (`Event`) manages and associates with instances of `Speaker` and a dynamic list of `EventTicket` objects.
* **Robust Enumerations (Enums):** Implementation of `EventStatus` using custom internal code attributes (`int`), private constructors, and state encapsulation.
* **Collection Manipulation:** Use of the *for-each* loop and generic lists (`List<EventTicket>`) to handle iterative processing and dynamic calculation of the event's total financial revenue.
* **Data Handling and Formatting:** Utilization of `LocalDate` combined with `DateTimeFormatter` for robust temporal data input and output, alongside `StringBuilder` to optimize the final report (receipt) generation.

## Tech Stack & Tools

* **Language:** Java 25 (JDK 25)
* **IDE:** IntelliJ IDEA

## Console Output Example

```text
EVENT SUMMARY:
Event Title: Java Advanced Bootcamp
Event Date: 25/10/2026
Status: CONFIRMED
Speaker: Nelio Alves (15/06/1985) - nelio@gmail.com
Tickets Sold:
VIP, $150.00, Quantity: 10, Subtotal: $1500.00
Regular, $70.00, Quantity: 50, Subtotal: $3500.00
Total Revenue: $5000.00
