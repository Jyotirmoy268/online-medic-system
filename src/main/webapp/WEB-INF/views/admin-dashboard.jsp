<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<header>
    <h1>Online Medic System</h1>
</header>

<div class="container">

    <h2>Admin Dashboard</h2>

    <h3>Welcome, Administrator!</h3>

    <p>Manage all healthcare services.</p>

    <div class="role-container">

        <div class="role-card">

            <h2>User Management</h2>

            <a href="/patients" class="btn">
                Manage Patients
            </a>

            <a href="/doctors" class="btn">
                Manage Doctors
            </a>

        </div>

        <div class="role-card">

            <h2>Appointments</h2>

            <a href="/admin/appointments" class="btn">
                View All Appointments
            </a>

        </div>

        <div class="role-card">

            <h2>Emergency Services</h2>

            <a href="/admin/ambulances" class="btn">
                Manage Ambulances
            </a>

            <a href="/admin/blood-banks" class="btn">
                Manage Blood Banks
            </a>

            <a href="/admin/pharmacies" class="btn">
                Manage Pharmacies
            </a>

        </div>

    </div>

    <div class="dashboard-links">

        <a href="/" class="btn">
            Back to Home
        </a>

        <form action="/logout" method="post"
              class="logout-form">

            <input type="hidden" name="csrfToken"
                   value="${sessionScope.csrfToken}">

            <button type="submit" class="btn logout-btn">
                Logout
            </button>

        </form>

    </div>

</div>

</body>
</html>