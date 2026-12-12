<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page import="java.time.LocalDate" %>

<%
    request.setAttribute("today", LocalDate.now().toString());
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Manage Availability</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<header>
    <h1>Online Medic System</h1>
</header>

<div class="registration-container">
    <div class="registration-card">

        <h1>Add Availability</h1>

        <p class="success-message">
            <c:out value="${successMessage}"/>
        </p>

        <p class="error-message">
            <c:out value="${errorMessage}"/>
        </p>

        <form action="/doctor/availability/add" method="post">

            <input type="hidden" name="csrfToken"
                   value="${sessionScope.csrfToken}">

            <div class="form-group">
                <label>Date</label>
                <input type="date" name="date" required>
            </div>

            <div class="form-group">
                <label>Start Time</label>
                <input type="time" name="startTime" required>
            </div>

            <div class="form-group">
                <label>End Time</label>
                <input type="time" name="endTime" required>
            </div>

            <button type="submit" class="btn register-btn">
                Add Slot
            </button>

        </form>

    </div>
</div>

<div class="table-wrapper">

    <h2>My Availability Slots</h2>

    <table border="1" cellpadding="10">

        <tr>
            <th>Slot ID</th>
            <th>Date</th>
            <th>Start Time</th>
            <th>End Time</th>
            <th>Status</th>
            <th>Delete</th>
        </tr>

        <c:forEach var="slot" items="${slots}">

            <tr>
                <td>${slot.availabilityId}</td>
                <td>${slot.availableDate}</td>
                <td>${slot.startTime}</td>
                <td>${slot.endTime}</td>

                <td>
                    <c:choose>
                        <c:when test="${slot.booked}">
                            Booked
                        </c:when>
                        <c:otherwise>
                            Unbooked
                        </c:otherwise>
                    </c:choose>
                </td>

                <td>
                  <c:choose>
                    <c:when test="${slot.availableDate.toString() lt today}">
                         Day passed
                    </c:when>

                    <c:when test="${slot.booked}">
                        <span style="color: gray;">Cannot Delete</span>
                    </c:when>

                    <c:otherwise>
                      <form action="/doctor/availability/delete/${slot.availabilityId}"
                             method="post">

                         <input type="hidden" name="csrfToken"
                             value="${sessionScope.csrfToken}">

                             <button type="submit" class="btn logout-btn"
                                onclick="return confirm('Delete this slot?')">
                                  Delete
                             </button>
                      </form>
                    </c:otherwise>
                  </c:choose>
                </td>
            </tr>

        </c:forEach>

    </table>

    <c:if test="${empty slots}">
        <p>No availability slots added yet.</p>
    </c:if>

    <a href="/doctor/dashboard" class="back-link">
        Back to Dashboard
    </a>

</div>

</body>
</html>