<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>

    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>MyMed | Online Medic System</title>

    <link rel="stylesheet" href="/css/home.css">

</head>

<body>

    <!-- Navigation Bar -->

    <nav class="navbar">

        <a href="/" class="logo">MyMed +</a>

        <div class="nav-links">
            <a href="/">Home</a>
            <a href="#services">Services</a>
            <a href="#accounts">Login</a>
            <a href="#about">About Us</a>
        </div>

    </nav>


    <!-- Success Message -->

    <c:if test="${not empty successMessage}">

        <p class="success-message">
            <c:out value="${successMessage}"/>
        </p>

    </c:if>


    <!-- Hero Section -->

    <section class="hero">

        <div class="hero-content">

            <p>ONLINE MEDIC SYSTEM</p>

            <h1>Your Healthcare,<br>Our Priority.</h1>

            <p>
                Book doctor appointments and access
                healthcare services in one place.
            </p>

            <a href="/patient/login" class="btn">
                Book Appointment
            </a>

            <a href="#services" class="btn-outline">
                Explore Services
            </a>

        </div>

    </section>


    <!-- Emergency Services -->

    <section class="section" id="services">

        <h2 class="section-title">Emergency Services</h2>

        <p class="section-description">
            Find essential healthcare services near you.
        </p>

        <div class="role-container">

            <div class="role-card">

                <div class="card-icon">🩸</div>

                <h2>Blood Services</h2>

                <p>Check blood availability near you.</p>

                <a href="/blood-banks" class="btn">
                    Find Blood
                </a>

            </div>


            <div class="role-card">

                <div class="card-icon">🚑</div>

                <h2>Ambulance Services</h2>

                <p>Find nearby ambulance contacts.</p>

                <a href="/ambulances" class="btn">
                    Find Ambulance
                </a>

            </div>


            <div class="role-card">

                <div class="card-icon">💊</div>

                <h2>Pharmacy Services</h2>

                <p>Check medicine availability.</p>

                <a href="/pharmacies" class="btn">
                    Find Medicine
                </a>

            </div>

        </div>

    </section>


    <!-- Account Section -->

    <section class="section account-section" id="accounts">

        <h2 class="section-title">Access Your Account</h2>

        <p class="section-description">
            Choose your role to continue.
        </p>

        <div class="role-container">

            <!-- Patient -->

            <div class="role-card">

                <div class="card-icon">👤</div>

                <h2>Patient</h2>

                <p>Find doctors and book appointments.</p>

                <a href="/patient/login" class="btn">
                    Patient Login
                </a>

                <a href="/register" class="secondary-link">
                    Patient Registration
                </a>

            </div>


            <!-- Doctor -->

            <div class="role-card">

                <div class="card-icon">🩺</div>

                <h2>Doctor</h2>

                <p>Manage availability and appointments.</p>

                <a href="/doctor/login" class="btn">
                    Doctor Login
                </a>

                <a href="/doctor/register" class="secondary-link">
                    Doctor Registration
                </a>

            </div>


            <!-- Admin -->

            <div class="role-card">

                <div class="card-icon">⚙️</div>

                <h2>Admin</h2>

                <p>Manage the Online Medic System.</p>

                <a href="/admin/login" class="btn">
                    Admin Login
                </a>

            </div>

        </div>

    </section>


    <!-- Footer -->

    <footer id="about">

        <div class="footer-container">

            <div class="footer-box">

                <h2>MyMed +</h2>

                <p>
                    MyMed is an online healthcare management
                    system designed to connect patients,
                    doctors and essential medical services
                    through a single digital platform.
                </p>

            </div>


            <div class="footer-box">

                <h3>Quick Links</h3>

                <a href="/">Home</a>
                <a href="#services">Services</a>
                <a href="/patient/login">Patient Login</a>
                <a href="/doctor/login">Doctor Login</a>

            </div>


            <div class="footer-box">

                <h3>Our Services</h3>

                <a href="/blood-banks">Blood Services</a>
                <a href="/ambulances">Ambulance Services</a>
                <a href="/pharmacies">Pharmacy Services</a>

            </div>

            <div class="footer-box">

                <h3>Developer Details</h3>

                <p>Developed by Jyotirmoy Chatterjee</p>

                <p>B.Tech in Information Technology</p>

                <a href="mailto:jyotirmoychatterjee268@gmail.com">
                    Email Me
                </a>

                <a href="https://github.com/jyotirmoy268"
                   target="_blank" rel="noopener noreferrer">
                    GitHub Profile
                </a>

            </div>

        </div>

        <div class="footer-bottom">

            <p>Online Medic System | Academic Project</p>
        </div>

    </footer>

    <script src="/js/app.js"></script>

</body>
</html>