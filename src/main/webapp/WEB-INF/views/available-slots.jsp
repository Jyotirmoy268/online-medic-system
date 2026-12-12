<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Available Slots</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<header>
    <h1>Online Medic System</h1>
</header>

<div class="table-wrapper">

    <h1>Available Appointment Slots</h1>

    <h2><c:out value="${doctor.name}"/></h2>

    <p><c:out value="${doctor.specialization}"/></p>

    <table border="1" cellpadding="10">

        <tr>
            <th>Slot ID</th>
            <th>Date</th>
            <th>Start Time</th>
            <th>End Time</th>
            <th>Status</th>
            <th>Action</th>
        </tr>

        <c:forEach var="slot" items="${slots}">

            <tr>
                <td>${slot.availabilityId}</td>
                <td>${slot.availableDate}</td>
                <td>${slot.startTime}</td>
                <td>${slot.endTime}</td>
                <td>Available</td>
                <td>
                    <form action="/patient/appointment/book/${slot.availabilityId}"
                          method="post">

                        <input type="hidden" name="csrfToken"
                               value="${sessionScope.csrfToken}">

                        <button type="submit" class="btn"
                                onclick="return confirm('Book this appointment?')">
                            Book Appointment
                        </button>

                    </form>
                </td>
            </tr>

        </c:forEach>

    </table>

    <c:if test="${empty slots}">
        <p>No available slots found.</p>
    </c:if>

    <a href="/doctors/search" class="back-link">
        Back to Doctors
    </a>

</div>

</body>
</html>