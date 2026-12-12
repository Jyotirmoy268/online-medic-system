<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Manage Appointments</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<header>
    <h1>Online Medic System</h1>
</header>

<div class="table-wrapper">

    <h1>All Appointments</h1>

    <table border="1" cellpadding="10">

        <tr>
            <th>Appointment ID</th>
            <th>Patient Name</th>
            <th>Doctor Name</th>
            <th>Specialization</th>
            <th>Date</th>
            <th>Start Time</th>
            <th>End Time</th>
            <th>Status</th>
        </tr>

        <c:forEach var="a" items="${appointments}">

            <tr>
                <td>${a.appointmentId}</td>

                <td>
                    <c:out value="${a.patient.name}"/>
                </td>

                <td>
                    <c:out value="${a.availability.doctor.name}"/>
                </td>

                <td>
                    <c:out value="${a.availability.doctor.specialization}"/>
                </td>

                <td>${a.availability.availableDate}</td>

                <td>${a.availability.startTime}</td>

                <td>${a.availability.endTime}</td>

                <td>${a.status}</td>

            </tr>

        </c:forEach>

    </table>

    <c:if test="${empty appointments}">
        <p>No appointments found.</p>
    </c:if>

    <a href="/admin/dashboard" class="btn">
        Back to Dashboard
    </a>

</div>

</body>
</html>