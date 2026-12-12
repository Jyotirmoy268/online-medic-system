<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Patient Appointments</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<header>
    <h1>Online Medic System</h1>
</header>

<div class="table-wrapper">

    <h1>Patient Appointments</h1>

    <p class="success-message">
        <c:out value="${successMessage}"/>
    </p>

    <p class="error-message">
        <c:out value="${errorMessage}"/>
    </p>

    <table border="1" cellpadding="10">

        <tr>
            <th>Appointment ID</th>
            <th>Patient Name</th>
            <th>Phone</th>
            <th>Date</th>
            <th>Start Time</th>
            <th>End Time</th>
            <th>Status</th>
            <th>Action</th>
        </tr>

        <c:forEach var="a" items="${appointments}">

            <tr>
                <td>${a.appointmentId}</td>
                <td><c:out value="${a.patient.name}"/></td>
                <td><c:out value="${a.patient.phone}"/></td>
                <td>${a.availability.availableDate}</td>
                <td>${a.availability.startTime}</td>
                <td>${a.availability.endTime}</td>
                <td>${a.status}</td>

                <td>
                    <c:choose>

                        <c:when test="${a.status eq 'BOOKED'}">

                            <form action="/doctor/appointments/complete/${a.appointmentId}"
                                  method="post">

                                <input type="hidden" name="csrfToken"
                                       value="${sessionScope.csrfToken}">

                                <button type="submit" class="btn">
                                    Complete
                                </button>

                            </form>

                        </c:when>

                        <c:otherwise>

                            <a href="/doctor/prescription/${a.appointmentId}"
                               class="btn">
                                Write Prescription
                            </a>

                        </c:otherwise>

                    </c:choose>
                </td>
            </tr>

        </c:forEach>

    </table>

    <c:if test="${empty appointments}">
        <p>No patient appointments found.</p>
    </c:if>

    <a href="/doctor/dashboard" class="back-link">
        Back to Dashboard
    </a>

</div>

</body>
</html>