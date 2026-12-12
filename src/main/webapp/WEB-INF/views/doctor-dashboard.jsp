
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Doctor Dashboard</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<header>
    <h1>Online Medic System</h1>
</header>

<div class="container">

    <h2>Doctor Dashboard</h2>

    <h3>Welcome, <c:out value="${name}"/>!</h3>

    <p>Manage your professional healthcare services.</p>

    <div class="profile-card">

        <h2>My Profile</h2>

        <div class="profile-photo-container">

            <c:choose>

                <c:when test="${not empty doctor.photo}">

                    <img src="/doctor/photo/${doctor.doctorId}"
                         class="profile-photo"
                         alt="Doctor Photo">

                </c:when>

                <c:otherwise>

                    <div class="default-avatar">
                        &#128100;
                    </div>

                </c:otherwise>

            </c:choose>

            <form action="/doctor/photo/upload"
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

        <p><strong>Doctor ID:</strong>
            <c:out value="${doctorId}"/>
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

        <p><strong>Specialization:</strong>
            <c:out value="${specialization}"/>
        </p>

        <p><strong>Qualification:</strong>
            <c:out value="${qualification}"/>
        </p>

        <p><strong>Experience:</strong>
            <c:out value="${experience}"/>
        </p>

        <h3 class="section-title">Clinic Location</h3>

        <p><strong>City:</strong>
            <c:out value="${city}"/>
        </p>

        <p><strong>District:</strong>
            <c:out value="${district}"/>
        </p>

        <p><strong>State:</strong>
            <c:out value="${state}"/>
        </p>

    </div>

    <div class="dashboard-links">

        <a href="/" class="btn">
            Back to Home
        </a>

        <a href="/doctor/availability" class="btn">
            Manage Availability
        </a>

        <a href="/doctor/appointments" class="btn">
            Patient Appointments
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
