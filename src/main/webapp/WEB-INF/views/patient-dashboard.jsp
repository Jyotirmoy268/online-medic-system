
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Patient Dashboard</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<header>
    <h1>Online Medic System</h1>
</header>

<div class="container">

    <h2>Patient Dashboard</h2>

    <h3>Welcome, <c:out value="${name}"/>!</h3>

    <p class="success-message">
        <c:out value="${successMessage}"/>
    </p>

    <p class="error-message">
        <c:out value="${errorMessage}"/>
    </p>

    <p>Manage your healthcare services.</p>

    <div class="profile-card">

        <h2>My Profile</h2>

        <div class="profile-photo-container">

            <c:choose>

                <c:when test="${not empty patient.photo}">

                    <img src="/patient/photo"
                         class="profile-photo"
                         alt="Patient Photo">

                </c:when>

                <c:otherwise>

                    <div class="default-avatar">
                        &#128100;
                    </div>

                </c:otherwise>

            </c:choose>

            <form action="/patient/photo/upload"
                  method="post"
                  enctype="multipart/form-data"
                  class="photo-form">

                <input type="hidden" name="csrfToken"
                       value="${sessionScope.csrfToken}">

                <input type="file" name="file"
                       accept="image/jpeg,image/png" required>

                <button type="submit" class="btn">
                    Upload Photo
                </button>

            </form>

        </div>

        <p><strong>Patient ID:</strong>
            <c:out value="${patientId}"/>
        </p>

        <p><strong>Name:</strong>
            <c:out value="${name}"/>
        </p>

        <p><strong>Email:</strong>
            <c:out value="${email}"/>
        </p>

        <p><strong>Phone:</strong>
            <c:out value="${phone}"/>
        </p>

    </div>

    <div class="dashboard-links">

        <a href="/doctors/search" class="btn">
            Find Doctors
        </a>

        <a href="/patient/appointments" class="btn">
            My Appointments
        </a>

        <a href="/ambulances" class="btn">
            Ambulance Services
        </a>
        <a href="/blood-banks" class="btn">
            Blood Services
        </a>
        <a href="/pharmacies" class="btn">
            Pharmacy Services
        </a>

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
