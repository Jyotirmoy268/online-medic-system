<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Login</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<header>
    <h1>Online Medic System</h1>
</header>

<div class="registration-container">

    <div class="registration-card">

        <h1>Admin Login</h1>

        <p class="form-subtitle">
            Login to manage the system
        </p>

        <p class="error-message">
            <c:out value="${loginError}"/>
        </p>

        <form action="/admin/login" method="post">

            <input type="hidden" name="csrfToken"
                   value="${sessionScope.csrfToken}">

            <div class="form-group">
                <label>Email</label>
                <input type="email" name="email" required>
            </div>

            <div class="form-group">
                <label>Password</label>
                <input type="password" name="password" required>
            </div>

            <button type="submit" class="btn register-btn">
                Login
            </button>

        </form>

        <a href="/" class="back-link">
            Back to Home
        </a>

    </div>

</div>

</body>
</html>