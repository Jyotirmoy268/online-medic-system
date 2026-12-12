
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Doctor Registration</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<div class="registration-container">

    <div class="registration-card doctor-card">

        <h1>Doctor Registration</h1>

        <p class="form-subtitle">
            Register your professional information
        </p>

        <form action="/doctor/register" method="post">

        <input type="hidden" name="csrfToken"
        value="${sessionScope.csrfToken}">

            <div class="form-grid">

                <div class="form-group">
                    <label>Doctor Name:</label>
                    <input type="text" name="name"
                           placeholder="Enter your name"
                           value="<c:out value='${doctor.name}'/>"
                           required>
                    <span class="error-message">${nameError}</span>
                </div>

                <div class="form-group">
                    <label>Email:</label>
                    <input type="email" name="email"
                           placeholder="Enter your email"
                           value="<c:out value='${doctor.email}'/>"
                           required>
                    <span class="error-message">${emailError}</span>
                </div>

                <div class="form-group">
                    <label>Specialization:</label>
                    <input type="text" name="specialization"
                           placeholder="Enter specialization"
                           value="<c:out value='${doctor.specialization}'/>"
                           required>
                    <span class="error-message">${specializationError}</span>
                </div>

                <div class="form-group">
                    <label>Phone:</label>
                    <input type="text" name="phone"
                           placeholder="Enter phone number"
                           value="<c:out value='${doctor.phone}'/>"
                           required>
                    <span class="error-message">${phoneError}</span>
                </div>

                <div class="form-group">
                    <label>Qualification:</label>
                    <input type="text" name="qualification"
                           placeholder="Enter qualification"
                           value="<c:out value='${doctor.qualification}'/>">
                </div>

                <div class="form-group">
                    <label>Experience:</label>
                    <input type="text" name="experience"
                           placeholder="Enter experience"
                           value="<c:out value='${doctor.experience}'/>">
                </div>
            </div>

            <h3 class="section-title">Clinic Location</h3>

            <div class="form-group">
                <label>City:</label>
                <input type="text" name="city"
                       placeholder="Enter city"
                       value="<c:out value='${doctor.city}'/>"
                       required>
                <span class="error-message">${cityError}</span>
            </div>

            <div class="form-group">
                <label>District:</label>
                <input type="text" name="district"
                       placeholder="Enter district"
                       value="<c:out value='${doctor.district}'/>"
                       required>
                <span class="error-message">${districtError}</span>
            </div>

            <div class="form-group">
                <label>State:</label>
                <input type="text" name="state"
                       placeholder="Enter state"
                       value="<c:out value='${doctor.state}'/>"
                       required>
                <span class="error-message">${stateError}</span>
            </div>

            <h3 class="section-title">Account Security</h3>

            <div class="form-grid">

                <div class="form-group">
                    <label>Password:</label>

                    <input type="password" name="password"
                        placeholder="Enter password"
                        autocomplete="new-password"
                        required>

                        <span class="error-message">${passwordError}</span>
                </div>

                <div class="form-group">
                     <label>Confirm Password:</label>

                    <input type="password" name="confirmPassword"
                    placeholder="Confirm password"
                    autocomplete="new-password"
                    required>

                    <span class="error-message">${confirmPasswordError}</span>
                </div>
            </div>

            <button type="submit" class="btn register-btn">
                Register Doctor
            </button>
        </form>

        <a href="/" class="back-link">Back to Home</a>

    </div>

</div>

</body>
</html>
