
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Patient Registration</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<div class="registration-container">

    <div class="registration-card">

        <h1>Patient Registration</h1>

        <p class="form-subtitle">
            Create your patient account
        </p>

        <form action="/register" method="post">

        <input type="hidden" name="csrfToken"
        value="${sessionScope.csrfToken}">

            <div class="form-group">
                <label>Full Name:</label>

                <input type="text" name="name"
                       placeholder="Enter your name"
                       value="<c:out value='${patient.name}'/>"
                       required>

                <span class="error-message">${nameError}</span>
            </div>

            <div class="form-group">
                <label>Email:</label>

                <input type="email" name="email"
                       placeholder="Enter your email"
                       value="<c:out value='${patient.email}'/>"
                       required>

                <span class="error-message">${emailError}</span>
            </div>

            <div class="form-group">
                <label>Phone:</label>

                <input type="text" name="phone"
                       placeholder="Enter phone number"
                       value="<c:out value='${patient.phone}'/>">

                <span class="error-message">${phoneError}</span>
            </div>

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
                       placeholder="Confirm your password"
                       autocomplete="new-password"
                       required>

                <span class="error-message">${confirmPasswordError}</span>
            </div>

            <button type="submit" class="btn register-btn">
                Register Patient
            </button>

        </form>

        <a href="/" class="back-link">Back to Home</a>

    </div>

</div>

</body>
</html>
