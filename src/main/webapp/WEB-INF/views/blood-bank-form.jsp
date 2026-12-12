<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Blood Bank Form</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<header>
    <h1>Online Medic System</h1>
</header>

<div class="registration-container">

    <div class="registration-card">

        <h1>
            ${empty bloodBank.bloodBankId
                ? 'Add Blood Bank' : 'Edit Blood Bank'}
        </h1>

        <form action="/admin/blood-banks/save" method="post">

            <input type="hidden" name="csrfToken"
                   value="${sessionScope.csrfToken}">

            <input type="hidden" name="bloodBankId"
                   value="${bloodBank.bloodBankId}">

            <div class="form-group">
                <label>Blood Bank Name</label>
                <input type="text" name="name"
                       value="<c:out value='${bloodBank.name}'/>"
                       required>
            </div>

            <div class="form-group">
                <label>Blood Group</label>

                <select name="bloodGroup" required>

                    <c:forEach var="group"
                               items="A+,A-,B+,B-,AB+,AB-,O+,O-">

                        <option value="${group}"
                            ${bloodBank.bloodGroup eq group
                                ? 'selected' : ''}>
                            ${group}
                        </option>

                    </c:forEach>

                </select>
            </div>

            <div class="form-group">
                <label>Available Units</label>
                <input type="number" name="units"
                       value="${bloodBank.units}"
                       min="0" required>
            </div>

            <div class="form-group">
                <label>Phone</label>
                <input type="tel" name="phone"
                       value="<c:out value='${bloodBank.phone}'/>"
                       required>
            </div>

            <div class="form-group">
                <label>City</label>
                <input type="text" name="city"
                       value="<c:out value='${bloodBank.city}'/>"
                       required>
            </div>

            <div class="form-group">
                <label>District</label>
                <input type="text" name="district"
                       value="<c:out value='${bloodBank.district}'/>"
                       required>
            </div>

            <div class="form-group">
                <label>State</label>
                <input type="text" name="state"
                       value="<c:out value='${bloodBank.state}'/>"
                       required>
            </div>

            <button type="submit" class="btn register-btn">
                Save Blood Bank
            </button>

        </form>

        <a href="/admin/blood-banks" class="back-link">
            Back to Blood Banks
        </a>

    </div>

</div>

</body>
</html>