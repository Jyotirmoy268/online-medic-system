<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Manage Blood Banks</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<header>
    <h1>Online Medic System</h1>
</header>

<div class="table-wrapper">

    <h1>Manage Blood Banks</h1>

    <p class="success-message">
        <c:out value="${successMessage}"/>
    </p>

    <p class="error-message">
        <c:out value="${errorMessage}"/>
    </p>


    <table border="1" cellpadding="10">

        <tr>
            <th>ID</th>
            <th>Blood Bank</th>
            <th>Blood Group</th>
            <th>Units</th>
            <th>Phone</th>
            <th>City</th>
            <th>District</th>
            <th>State</th>
            <th>Edit</th>
            <th>Delete</th>
        </tr>

        <c:forEach var="b" items="${bloodBanks}">

            <tr>
                <td>${b.bloodBankId}</td>
                <td><c:out value="${b.name}"/></td>
                <td><c:out value="${b.bloodGroup}"/></td>
                <td>${b.units}</td>
                <td><c:out value="${b.phone}"/></td>
                <td><c:out value="${b.city}"/></td>
                <td><c:out value="${b.district}"/></td>
                <td><c:out value="${b.state}"/></td>

                <td>
                    <a href="/admin/blood-banks/edit/${b.bloodBankId}">
                        Edit
                    </a>
                </td>

                <td>
                    <form action="/admin/blood-banks/delete/${b.bloodBankId}"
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

    <c:if test="${empty bloodBanks}">
        <p>No blood bank records found.</p>
    </c:if>

    <a href="/admin/blood-banks/add" class="btn">
       Add Blood Bank
    </a> &nbsp;

    <a href="/admin/dashboard" class="btn">
        Back to Dashboard
    </a>

</div>

</body>
</html>