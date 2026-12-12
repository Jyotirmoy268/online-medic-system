<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Manage Pharmacies</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<header>
    <h1>Online Medic System</h1>
</header>

<div class="table-wrapper">

    <h1>Manage Pharmacies</h1>

    <p class="success-message">
        <c:out value="${successMessage}"/>
    </p>

    <p class="error-message">
        <c:out value="${errorMessage}"/>
    </p>



    <table border="1" cellpadding="10">

        <tr>
            <th>ID</th>
            <th>Pharmacy</th>
            <th>Medicine</th>
            <th>Price</th>
            <th>Stock</th>
            <th>Phone</th>
            <th>City</th>
            <th>District</th>
            <th>State</th>
            <th>Edit</th>
            <th>Delete</th>
        </tr>

        <c:forEach var="p" items="${pharmacies}">

            <tr>
                <td>${p.pharmacyId}</td>
                <td><c:out value="${p.name}"/></td>
                <td><c:out value="${p.medicineName}"/></td>
                <td>₹${p.price}</td>
                <td>${p.stock}</td>
                <td><c:out value="${p.phone}"/></td>
                <td><c:out value="${p.city}"/></td>
                <td><c:out value="${p.district}"/></td>
                <td><c:out value="${p.state}"/></td>

                <td>
                    <a href="/admin/pharmacies/edit/${p.pharmacyId}">
                        Edit
                    </a>
                </td>

                <td>
                    <form action="/admin/pharmacies/delete/${p.pharmacyId}"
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

    <c:if test="${empty pharmacies}">
        <p>No pharmacy records found.</p>
    </c:if>

    <a href="/admin/pharmacies/add" class="btn">
       Add Pharmacy
    </a> &nbsp;

    <a href="/admin/dashboard" class="btn">
        Back to Dashboard
    </a>

</div>

</body>
</html>