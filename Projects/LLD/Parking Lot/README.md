# Parking Lot Management System

A Java-based Low-Level Design (LLD) project that demonstrates object-oriented programming principles and design patterns through a real-world Parking Lot Management System.

## Overview

The system manages vehicle parking across multiple floors. It supports cars and bikes, automatically assigns available parking spots, calculates parking fees, and handles payment during vehicle exit.

## Features

- Supports Car and Bike vehicles.
- Multi-floor parking management.
- Separate parking spots for different vehicle types.
- Automatic parking spot allocation.
- Vehicle entry and exit management.
- Parking fee calculation based on vehicle type and duration.
- Multiple payment methods: Card, UPI, and Cash.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- UML Class Diagrams

## Project Structure

```text
Parking Lot/
├── gates/
├── main/
├── parking/
├── payment/
├── vehicle/
├── images/
└── README.md
```

## UML Class Diagrams

The following diagrams represent the system's classes, responsibilities, and relationships.

### Complete System Design

<img src="images/parking_lot_uml_full.png" alt="Main and Gate Management UML Diagram">

### Main and Gate Management

<img src="images/main_uml.png" width="70%" height="40%" alt="Main and Gate Management UML Diagram">

### Parking Management

<img src="images/parking_lot_uml.png" width="70%" height="50%" alt="Main and Gate Management UML Diagram">


### Vehicle Management

<img src="images/vehicle_uml.png" width="70%" height="50%" alt="Main and Gate Management UML Diagram">


### Payment Management

<img src="images/payment_uml.png" width="70%" height="50%" alt="Main and Gate Management UML Diagram">


## Design Patterns

### 1. Factory Design Pattern

Used in `VehicleFactory` to create vehicle objects such as `CarVehicle` and `BikeVehicle` based on the vehicle type.

### 2. Strategy Design Pattern

Used in the payment module to support different payment methods through a common `PaymentStrategy` interface.

## OOP Concepts

| Concept | Implementation |
|---|---|
| Encapsulation | Controlled access to parking spot state |
| Abstraction | Abstract Vehicle and ParkingSpot classes |
| Inheritance | CarVehicle, BikeVehicle, CarParking, and BikeParking |
| Polymorphism | Overridden methods for fee calculation and parking validation |

## Application Flow

### Vehicle Entry

1. The vehicle enters through the EntranceGate.
2. VehicleFactory creates the appropriate vehicle object.
3. ParkingLot searches for an available spot.
4. ParkingFloor finds a compatible parking spot.
5. The vehicle is assigned to the spot.

### Vehicle Exit

1. The user provides the parking spot number.
2. ExitGate retrieves the parked vehicle.
3. The parking fee is calculated.
4. The user selects a payment method.
5. The payment process is initiated.
6. The parking spot is vacated.

## Future Improvements

- Database integration for persistent parking records.
- Support for additional vehicle types.
- Multiple entry and exit gates.
- Improved payment success and failure handling.
- Unit testing for parking and payment operations.

---