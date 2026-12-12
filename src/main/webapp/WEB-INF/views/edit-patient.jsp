
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Patient</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<div class="registration-container">

    <div class="registration-card">

        <h1>Edit Patient Details</h1>

        <p class="form-subtitle">
            Update patient information
        </p>

        <input type="hidden" name="csrfToken"
               value="${sessionScope.csrfToken}">

        <form action="/patients/update" method="post">

            <input type="hidden" name="patientId"
                   value="${patient.patientId}">

            <div class="form-group">
                <label>Full Name:</label>

                <input type="text" name="name"
                       value="<c:out value='${patient.name}'/>"
                       required>

                <span class="error-message">${nameError}</span>
            </div>

            <div class="form-group">
                <label>Email:</label>

                <input type="email" name="email"
                       value="<c:out value='${patient.email}'/>"
                       required>

                <span class="error-message">${emailError}</span>
            </div>

            <div class="form-group">
                <label>Phone:</label>

                <input type="text" name="phone"
                       value="<c:out value='${patient.phone}'/>">

                <span class="error-message">${phoneError}</span>
            </div>

            <button type="submit" class="btn register-btn">
                Update Patient
            </button>

        </form>

        <a href="/patients" class="back-link">
            Back to Patients
        </a>

    </div>

</div>

</body>
</html>
