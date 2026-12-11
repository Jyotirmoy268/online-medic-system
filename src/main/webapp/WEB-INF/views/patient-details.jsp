
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Patient Details</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<div class="details-container">

    <div class="details-card">

        <h1>Patient Details</h1>

        <p class="details-subtitle">
            Registered patient information
        </p>

        <div class="details-item">
            <label>Patient ID</label>
            <p>${patient.patientId}</p>
        </div>

        <div class="details-item">
            <label>Full Name</label>
            <p><c:out value="${patient.name}"/></p>
        </div>

        <div class="details-item">
            <label>Email</label>
            <p><c:out value="${patient.email}"/></p>
        </div>

        <div class="details-item">
            <label>Phone</label>
            <p><c:out value="${patient.phone}"/></p>
        </div>

        <a href="/patients" class="btn details-btn">
            Back to Patients
        </a>

    </div>

</div>

</body>
</html>
