
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Doctor Details</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<div class="details-container">

    <div class="details-card">

        <h1>Doctor Details</h1>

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

        </div>

        <p class="details-subtitle">
            Professional information
        </p>

        <div class="details-item">
            <label>Doctor ID</label>
            <p>${doctor.doctorId}</p>
        </div>

        <div class="details-item">
            <label>Doctor Name</label>
            <p><c:out value="${doctor.name}"/></p>
        </div>

        <div class="details-item">
            <label>Email</label>
            <p><c:out value="${doctor.email}"/></p>
        </div>

        <div class="details-item">
            <label>Phone</label>
            <p><c:out value="${doctor.phone}"/></p>
        </div>

        <div class="details-item">
            <label>Specialization</label>
            <p><c:out value="${doctor.specialization}"/></p>
        </div>

        <div class="details-item">
            <label>Qualification</label>
            <p><c:out value="${doctor.qualification}"/></p>
        </div>

        <div class="details-item">
            <label>Experience</label>
            <p><c:out value="${doctor.experience}"/></p>
        </div>

        <h3 class="section-title">Clinic Location</h3>

        <div class="details-item">
            <label>City</label>
            <p><c:out value="${doctor.city}"/></p>
        </div>

        <div class="details-item">
            <label>District</label>
            <p><c:out value="${doctor.district}"/></p>
        </div>

        <div class="details-item">
            <label>State</label>
            <p><c:out value="${doctor.state}"/></p>
        </div>

        <a href="/patient/availability/${doctor.doctorId}"
           class="btn details-btn">
            Check Availability
        </a>

        <a href="/doctors/search" class="btn details-btn">
            Back to Doctors
        </a>

    </div>

</div>

</body>
</html>
