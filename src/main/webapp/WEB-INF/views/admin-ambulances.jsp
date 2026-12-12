<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Manage Ambulances</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<header>
    <h1>Online Medic System</h1>
</header>

<div class="table-wrapper">

    <h1>Manage Ambulances</h1>

    <p class="success-message">
        <c:out value="${successMessage}"/>
    </p>

    <table border="1" cellpadding="10">

        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Phone</th>
            <th>City</th>
            <th>District</th>
            <th>State</th>
            <th>Status</th>
            <th>Edit</th>
            <th>Delete</th>
        </tr>

        <c:forEach var="a" items="${ambulances}">

            <tr>
                <td>${a.ambulanceId}</td>
                <td><c:out value="${a.name}"/></td>
                <td><c:out value="${a.phone}"/></td>
                <td><c:out value="${a.city}"/></td>
                <td><c:out value="${a.district}"/></td>
                <td><c:out value="${a.state}"/></td>

                <td>
                    ${a.available ? 'Available' : 'Unavailable'}
                </td>

                <td>
                    <a href="/admin/ambulances/edit/${a.ambulanceId}">
                        Edit
                    </a>
                </td>

                <td>
                    <form action="/admin/ambulances/delete/${a.ambulanceId}"
                          method="post"
                          onsubmit="return confirm('Delete this record?')">

                        <input type="hidden" name="csrfToken"
                               value="${sessionScope.csrfToken}">

                        <button type="submit">Delete</button>

                    </form>
                </td>

            </tr>

        </c:forEach>

    </table>

    <c:if test="${empty ambulances}">
        <p>No ambulance records found.</p>
    </c:if>

    <a href="/admin/ambulances/add" class="btn">
        Add Ambulance
    </a> &nbsp;

    <a href="/admin/dashboard" class="btn">
        Back to Dashboard
    </a>

</div>

</body>
</html>