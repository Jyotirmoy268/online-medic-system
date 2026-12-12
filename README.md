# MyMed – Online Medic System

MyMed is a full-stack web-based healthcare management system designed to connect patients, doctors and essential medical services through a single digital platform.

## Project Objectives

- Simplify doctor appointment booking.
- Help doctors manage availability and patient appointments.
- Provide access to ambulance, blood and pharmacy service information.
- Provide digital prescriptions in PDF format.
- Enable centralized administration.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming |
| Spring Boot | Application development |
| Spring MVC | Web application architecture |
| Spring Data JPA | Database operations |
| Hibernate | Object-relational mapping |
| MySQL | Database management |
| JSP | Dynamic web pages |
| HTML, CSS, JavaScript | Frontend development |
| Maven | Dependency management |
| OpenPDF | PDF generation |
| Git and GitHub | Version control |
| IntelliJ IDEA | Development environment |

## Project Modules

### Patient Module

- Patient registration and login
- Profile photo upload
- Doctor search by name, specialization and location
- Check doctor availability
- Book appointments
- View appointment history
- Download prescriptions as PDF

### Doctor Module

- Doctor registration and login
- Profile management
- Profile photo upload
- Manage availability slots
- View patient appointments
- Complete appointments
- Create and update prescriptions

### Emergency Services Module

- Search ambulance services by location
- Search blood availability by blood group and location
- Search pharmacy services and medicine availability

### Admin Module

- Admin authentication
- Manage registered patients
- Manage registered doctors
- View appointments
- Manage ambulance services
- Manage blood services
- Manage pharmacy services

## Security Features

- Session-based authentication
- Role-based access control
- BCrypt password hashing for patients and doctors
- CSRF token validation
- Input validation
- Appointment ownership verification
- Profile photo access restrictions

## Project Architecture

The application follows a layered MVC architecture:

JSP View → Controller → Service → Repository → MySQL Database

## Database Tables

- patients
- doctors
- doctor_availability
- appointments
- prescriptions
- ambulances
- blood_banks
- pharmacies

## Installation and Setup

1. Clone the GitHub repository.
2. Open the project in IntelliJ IDEA.
3. Install Java 21 and MySQL.
4. Create a MySQL database named `online_medic_db`.
5. Configure the database and admin environment variables.
6. Reload Maven dependencies.
7. Run the Spring Boot application.
8. Open `http://localhost:8081/` in your browser.

## Environment Variables

- DB_USERNAME
- DB_PASSWORD
- ADMIN_EMAIL
- ADMIN_PASSWORD

Profile photos are stored locally in the uploads directory.

## Future Enhancements

- Appointment cancellation and rescheduling
- Email and SMS notifications
- Online payment integration
- Real-time ambulance tracking
- Doctor verification
- Cloud deployment
- Enhanced security and audit logging

## Developer

**Jyotirmoy Chatterjee**

B.Tech in Information Technology

- Email: YOUR_GMAIL
- GitHub: YOUR_GITHUB_PROFILE

## Disclaimer

This project is developed for academic and educational purposes. It is not intended for real medical emergencies or clinical use.
