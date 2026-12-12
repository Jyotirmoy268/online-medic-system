
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Doctor</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<div class="registration-container">

    <div class="registration-card doctor-card">

        <h1>Edit Doctor Details</h1>

        <p class="form-subtitle">
            Update professional and clinic information
        </p>

        <form action="/doctors/update" method="post">

        <input type="hidden" name="csrfToken"
        value="${sessionScope.csrfToken}">

            <input type="hidden" name="doctorId"
                   value="${doctor.doctorId}">

            <div class="form-grid">

                <div class="form-group">
                    <label>Doctor Name:</label>
                    <input type="text" name="name"
                           value="<c:out value='${doctor.name}'/>"
                           required>
                    <span class="error-message">${nameError}</span>
                </div>

                <div class="form-group">
                    <label>Email:</label>
                    <input type="email" name="email"
                           value="<c:out value='${doctor.email}'/>"
                           required>
                    <span class="error-message">${emailError}</span>
                </div>

                <div class="form-group">
                    <label>Specialization:</label>
                    <input type="text" name="specialization"
                           value="<c:out value='${doctor.specialization}'/>"
                           required>
                    <span class="error-message">${specializationError}</span>
                </div>

                <div class="form-group">
                    <label>Phone:</label>
                    <input type="text" name="phone"
                           value="<c:out value='${doctor.phone}'/>"
                           required>
                    <span class="error-message">${phoneError}</span>
                </div>

                <div class="form-group">
                    <label>Qualification:</label>
                    <input type="text" name="qualification"
                           value="<c:out value='${doctor.qualification}'/>">
                </div>

                <div class="form-group">
                    <label>Experience:</label>
                    <input type="text" name="experience"
                           value="<c:out value='${doctor.experience}'/>">
                </div>

            </div>

            <h3 class="section-title">Clinic Location</h3>

            <div class="form-group">
                <label>City:</label>
                <input type="text" name="city"
                       value="<c:out value='${doctor.city}'/>"
                       required>
                <span class="error-message">${cityError}</span>
            </div>

            <div class="form-group">
                <label>District:</label>
                <input type="text" name="district"
                       value="<c:out value='${doctor.district}'/>"
                       required>
                <span class="error-message">${districtError}</span>
            </div>

            <div class="form-group">
                <label>State:</label>
                <input type="text" name="state"
                       value="<c:out value='${doctor.state}'/>"
                       required>
                <span class="error-message">${stateError}</span>
            </div>

            <button type="submit" class="btn register-btn">
                Update Doctor
            </button>

        </form>

        <a href="/doctors" class="back-link">
            Back to Doctors
        </a>

    </div>

</div>

</body>
</html>
