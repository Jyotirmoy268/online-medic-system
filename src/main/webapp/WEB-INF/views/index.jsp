
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>

    <title>Online Medic System</title>

    <!-- Connecting CSS -->
    <link rel="stylesheet" href="/css/style.css">

</head>

<body>

    <header>
        <h1>Online Medic System</h1>
    </header>

    <% if (request.getAttribute("successMessage") != null) { %>

        <p style="color: green;" align="center">
            <%= request.getAttribute("successMessage") %>
        </p>

    <% } %>

    <div class="container">

        <h2>Your Healthcare, Our Priority!</h2>

        <p>
            Book doctor appointments and access
            emergency medical services.
        </p>

        <div class="role-container">

            <!-- Patient Section -->

            <div class="role-card">

                <h2>Patient</h2>

                <p>Find doctors and book appointments.</p>

                <a href="/register" class="btn">
                    Patient Registration
                </a>

                <a href="/patient/dashboard" class="btn">
                    Patient Dashboard
                </a>

            </div>

            <!-- Doctor Section -->

            <div class="role-card">

                <h2>Doctor</h2>

                <p>Manage patients and appointments.</p>

                <a href="/doctor/register" class="btn">
                    Doctor Registration
                </a>

                <a href="/doctor/dashboard" class="btn">
                    Doctor Dashboard
                </a>

            </div>

        </div>

    </div>

    <!-- Connecting JavaScript -->
    <script src="/js/app.js"></script>

</body>
</html>
