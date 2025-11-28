# Vehicle Booking System

## Overview
The Vehicle Booking System is an online platform that allows users to book vehicles such as cars and motorcycles. The system consists of a Java backend service, a Python service, and a frontend application. 

## Project Structure
```
vehicle-booking-system
├── java-service
│   ├── pom.xml
│   └── src
│       ├── main
│       │   └── java
│       │       └── com
│       │           └── example
│       │               └── booking
│       │                   ├── Application.java
│       │                   ├── model
│       │                   │   ├── User.java
│       │                   │   ├── Customer.java
│       │                   │   ├── Driver.java
│       │                   │   ├── Admin.java
│       │                   │   ├── Vehicle.java
│       │                   │   ├── Car.java
│       │                   │   ├── Motor.java
│       │                   │   ├── Order.java
│       │                   │   ├── Route.java
│       │                   │   ├── Payment.java
│       │                   │   ├── Promo.java
│       │                   │   ├── TripHistory.java
│       │                   │   ├── Notification.java
│       │                   │   └── Rating.java
│       │                   ├── controller
│       │                   │   ├── BookingController.java
│       │                   │   ├── PaymentController.java
│       │                   │   └── UserController.java
│       │                   ├── repository
│       │                   │   ├── UserRepository.java
│       │                   │   └── OrderRepository.java
│       │                   └── service
│       │                       ├── BookingService.java
│       │                       └── PaymentService.java
│       └── test
│           └── java
│               └── com
│                   └── example
│                       └── booking
│                           ├── BookingServiceTest.java
│                           └── OrderRepositoryTest.java
├── python-service
│   ├── requirements.txt
│   └── booking
│       ├── __init__.py
│       ├── models
│       │   ├── user.py
│       │   ├── customer.py
│       │   ├── driver.py
│       │   ├── admin.py
│       │   ├── vehicle.py
│       │   ├── car.py
│       │   ├── motor.py
│       │   ├── order.py
│       │   ├── route.py
│       │   ├── payment.py
│       │   ├── promo.py
│       │   ├── trip_history.py
│       │   ├── notification.py
│       │   └── rating.py
│       ├── services
│       │   ├── booking_service.py
│       │   └── payment_service.py
│       └── tests
│           └── test_booking.py
├── frontend
│   ├── index.html
│   ├── css
│   │   ├── style.css
│   │   └── responsive.css
│   ├── js
│   │   ├── app.js
│   │   ├── booking.js
│   │   ├── payment.js
│   │   └── utils.js
│   └── pages
│       ├── login.html
│       ├── dashboard.html
│       ├── booking.html
│       ├── payment.html
│       ├── profile.html
│       └── history.html
└── README.md
```

## Setup Instructions

### Java Service
1. Navigate to the `java-service` directory.
2. Ensure you have Maven installed.
3. Run `mvn clean install` to build the project.
4. Start the application using `mvn spring-boot:run`.

### Python Service
1. Navigate to the `python-service` directory.
2. Ensure you have Python and pip installed.
3. Install the required packages using `pip install -r requirements.txt`.
4. Run the Python service.

### Frontend
1. Open the `frontend/index.html` file in a web browser to access the application.

## Features
- User registration and login
- Vehicle booking for cars and motorcycles
- Payment processing
- Order history tracking
- Admin dashboard for managing users and vehicles

## Technologies Used
- Java (Spring Boot) for backend service
- Python for additional service functionalities
- HTML, CSS, and JavaScript for frontend development

## Contributing
Feel free to fork the repository and submit pull requests for any improvements or features.