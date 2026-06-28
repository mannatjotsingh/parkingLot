# Smart Parking Lot System

## Project Overview

The Smart Parking Lot System is a Java console-based application that simulates the backend of a parking lot. It automatically allocates parking spots based on vehicle type, records vehicle entry and exit, calculates parking fees, and updates parking spot availability in real time.

The project demonstrates Low Level Design (LLD), Object-Oriented Programming (OOP), SOLID principles, Strategy Design Pattern, and basic concurrency handling.

---

# Features

- Vehicle Check-In
- Vehicle Check-Out
- Automatic Parking Spot Allocation
- Parking Fee Calculation
- Real-Time Parking Spot Availability
- Parking Ticket Generation
- Thread-safe Check-In and Check-Out using synchronized methods

---

# Project Structure

```
com.airtribe.parkinglot
│
├── entity
│   ├── Vehicle
│   ├── VehicleType
│   ├── ParkingSpot
│   ├── SpotType
│   ├── ParkingTicket
│   ├── ParkingFloor
│   └── ParkingLot
│
├── strategy
│   ├── SpotAllocationStrategy
│   ├── DefaultSpotAllocationStrategy
│   ├── FeeStrategy
│   └── DefaultFeeStrategy
│
├── service
│   └── ParkingService
│
├── util
│   └── IdGenerator
│
└── Main
```

---

# Functional Requirements Implemented

## Parking Spot Allocation

When a vehicle enters, the system automatically finds the first available parking spot matching the vehicle type.

Example:

- Motorcycle → Motorcycle Spot
- Car → Car Spot
- Bus → Large Spot

---

## Vehicle Check-In

The system records:

- Ticket ID
- Vehicle Details
- Parking Spot
- Entry Time

---

## Vehicle Check-Out

The system records:

- Exit Time
- Parking Duration
- Parking Fee

The parking spot becomes available again.

---

## Parking Fee Calculation

Parking fee is calculated based on:

- Vehicle Type
- Number of Hours

Current pricing:

| Vehicle | Rate |
|----------|------|
| Motorcycle | ₹10/hour |
| Car | ₹20/hour |
| Bus | ₹50/hour |

---

## Real-Time Availability

Parking spots are updated immediately.

Occupied Spot

```
available = false
```

Vacated Spot

```
available = true
```

---

# Spot Allocation Algorithm

1. Determine required parking spot type from vehicle type.
2. Iterate through available parking spots.
3. Return the first available matching spot.
4. If no suitable spot exists, deny entry.

Time Complexity:

O(n)

---

# Fee Calculation Algorithm

1. Calculate parking duration.
2. Determine hourly rate based on vehicle type.
3. Fee = Hourly Rate × Hours Parked

---

# Concurrency Handling

The application uses the synchronized keyword in:

- checkIn()
- checkOut()

This prevents multiple vehicles from being assigned the same parking spot simultaneously.

---

# OOP Concepts Used

## Encapsulation

All entity fields are private and accessed using getters and setters.

Classes:

- Vehicle
- ParkingSpot
- ParkingTicket

---

## Abstraction

Interfaces hide implementation details.

Interfaces:

- SpotAllocationStrategy
- FeeStrategy

---

## Polymorphism

ParkingService works with interface references instead of concrete implementations.

Example:

```
FeeStrategy feeStrategy =
new DefaultFeeStrategy();
```

---

# SOLID Principles

## Single Responsibility Principle (SRP)

Each class has one responsibility.

Examples:

Vehicle → Vehicle information

ParkingSpot → Spot information

ParkingService → Parking operations

FeeStrategy → Fee calculation

---

## Open Closed Principle (OCP)

New fee calculation or parking allocation algorithms can be added without modifying existing code.

Example:

```
WeekendFeeStrategy
VIPParkingStrategy
```

---

## Dependency Inversion Principle (DIP)

ParkingService depends on interfaces instead of concrete classes.

```
FeeStrategy
SpotAllocationStrategy
```

---

# Design Pattern Used

## Strategy Pattern

Used for:

- Parking Spot Allocation
- Parking Fee Calculation

Advantages:

- Easily replace allocation algorithm
- Easily replace fee calculation algorithm
- Follows Open Closed Principle

---

# Class Diagram

```
                 +----------------------+
                 |      Vehicle         |
                 +----------------------+
                 | vehicleNumber        |
                 | vehicleType          |
                 +----------------------+

                           |

                           |

                 +----------------------+
                 |   ParkingTicket      |
                 +----------------------+
                 | ticketId             |
                 | entryTime            |
                 | exitTime             |
                 | fee                  |
                 +----------------------+
                 | Vehicle              |
                 | ParkingSpot          |
                 +----------------------+

                           |

                           |

                 +----------------------+
                 |    ParkingSpot       |
                 +----------------------+
                 | spotId               |
                 | spotType             |
                 | available            |
                 +----------------------+

ParkingService
        |
        |----uses-------------------->
        |
SpotAllocationStrategy

ParkingService
        |
        |----uses-------------------->
        |
FeeStrategy
```

---

# Sample Menu

```
========= SMART PARKING LOT =========

1. Check In Vehicle

2. Check Out Vehicle

3. Show Available Spots

4. Show Parking Tickets

5. Exit
```

---

# How to Run

1. Clone the repository

```
git clone <repository-url>
```

2. Open in Eclipse or IntelliJ.

3. Run

```
Main.java
```

4. Use the console menu.

---

# Future Improvements

- Multiple parking floors
- Reservation system
- Dynamic pricing
- Database integration
- REST APIs
