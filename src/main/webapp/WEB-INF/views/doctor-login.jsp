
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Doctor Login</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<div class="registration-container">

    <div class="registration-card">

        <h1>Doctor Login</h1>

        <p class="form-subtitle">
            Login to your doctor account
        </p>

        <form action="/doctor/login" method="post">

            <input type="hidden" name="csrfToken"
            value="${sessionScope.csrfToken}">

            <div class="form-group">
                <label>Email:</label>

                <input type="email" name="email"
                       placeholder="Enter your email"
                       value="<c:out value='${email}'/>"
                       autocomplete="username"
                       required>
            </div>

            <div class="form-group">
                <label>Password:</label>

                <input type="password" name="password"
                       placeholder="Enter your password"
                       autocomplete="current-password"
                       required>
            </div>

            <span class="error-message">${loginError}</span>

            <button type="submit" class="btn register-btn">
                Login
            </button>

        </form>

        <a href="/doctor/register" class="back-link">
            Don't have an account? Register
        </a>

        <a href="/" class="back-link">
            Back to Home
        </a>

    </div>

</div>

</body>
</html>
