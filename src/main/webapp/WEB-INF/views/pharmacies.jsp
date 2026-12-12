<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Pharmacy Services</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<header>
    <h1>Online Medic System</h1>
</header>

<div class="search-container">

    <h1>Pharmacy Services</h1>

    <form action="/pharmacies" method="get" class="search-form">

        <div class="search-fields">

            <div class="form-group">
                <label>Medicine Name</label>
                <input type="text" name="medicineName"
                       value="<c:out value='${medicineName}'/>">
            </div>

            <div class="form-group">
                <label>City</label>
                <input type="text" name="city"
                       value="<c:out value='${city}'/>">
            </div>

            <div class="form-group">
                <label>District</label>
                <input type="text" name="district"
                       value="<c:out value='${district}'/>">
            </div>

            <div class="form-group">
                <label>State</label>
                <input type="text" name="state"
                       value="<c:out value='${state}'/>">
            </div>

        </div>

        <button type="submit" class="btn">Search</button>

        <a href="/pharmacies" class="btn reset-btn">
            Reset
        </a>

    </form>

    <p class="form-subtitle">
        Demo inventory. Contact the pharmacy to confirm
        stock and prices.
    </p>

    <div class="table-wrapper">

        <table border="1" cellpadding="10">

            <tr>
                <th>Pharmacy</th>
                <th>Medicine</th>
                <th>Price</th>
                <th>Phone</th>
                <th>City</th>
                <th>District</th>
                <th>State</th>
                <th>Status</th>
            </tr>

            <c:forEach var="p" items="${pharmacies}">

                <tr>
                    <td><c:out value="${p.name}"/></td>
                    <td><c:out value="${p.medicineName}"/></td>
                    <td>₹${p.price}</td>
                    <%-- <td>${p.stock}</td> --%>
                    <td><c:out value="${p.phone}"/></td>
                    <td><c:out value="${p.city}"/></td>
                    <td><c:out value="${p.district}"/></td>
                    <td><c:out value="${p.state}"/></td>

                    <td>
                        <c:choose>
                            <c:when test="${p.stock gt 0}">
                                Available
                            </c:when>
                            <c:otherwise>
                                Out of Stock
                            </c:otherwise>
                        </c:choose>
                    </td>
                </tr>

            </c:forEach>

        </table>

        <c:if test="${empty pharmacies}">
            <p>No medicines found.</p>
        </c:if>

    </div>

    <a href="/" class="back-link">Back to Home</a>

</div>

</body>
</html>