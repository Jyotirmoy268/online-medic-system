<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Ambulance Form</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<header>
    <h1>Online Medic System</h1>
</header>

<div class="registration-container">

    <div class="registration-card">

        <h1>
            ${empty ambulance.ambulanceId
                ? 'Add Ambulance' : 'Edit Ambulance'}
        </h1>

        <form action="/admin/ambulances/save" method="post">

            <input type="hidden" name="csrfToken"
                   value="${sessionScope.csrfToken}">

            <input type="hidden" name="ambulanceId"
                   value="${ambulance.ambulanceId}">

            <div class="form-group">
                <label>Ambulance Name</label>
                <input type="text" name="name"
                       value="<c:out value='${ambulance.name}'/>"
                       required>
            </div>

            <div class="form-group">
                <label>Phone</label>
                <input type="tel" name="phone"
                       value="<c:out value='${ambulance.phone}'/>"
                       required>
            </div>

            <div class="form-group">
                <label>City</label>
                <input type="text" name="city"
                       value="<c:out value='${ambulance.city}'/>"
                       required>
            </div>

            <div class="form-group">
                <label>District</label>
                <input type="text" name="district"
                       value="<c:out value='${ambulance.district}'/>"
                       required>
            </div>

            <div class="form-group">
                <label>State</label>
                <input type="text" name="state"
                       value="<c:out value='${ambulance.state}'/>"
                       required>
            </div>

            <div class="form-group">
                <label>Availability</label>

                <select name="available">

                    <option value="true"
                        ${ambulance.available ? 'selected' : ''}>
                        Available
                    </option>

                    <option value="false"
                        ${!ambulance.available ? 'selected' : ''}>
                        Unavailable
                    </option>

                </select>
            </div>

            <button type="submit" class="btn register-btn">
                Save Ambulance
            </button>

        </form>

        <a href="/admin/ambulances" class="back-link">
            Back to Ambulances
        </a>

    </div>

</div>

</body>
</html>