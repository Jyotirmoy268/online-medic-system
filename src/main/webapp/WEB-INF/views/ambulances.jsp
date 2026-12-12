<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Ambulance Services</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<header>
    <h1>Online Medic System</h1>
</header>

<div class="search-container">

    <h1>Ambulance Services</h1>

    <form action="/ambulances" method="get" class="search-form">

        <div class="search-fields">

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

        <a href="/ambulances" class="btn reset-btn">
            Reset
        </a>

    </form>

    <div class="table-wrapper">

        <table border="1" cellpadding="10">

            <tr>
                <th>Name</th>
                <th>Phone</th>
                <th>City</th>
                <th>District</th>
                <th>State</th>
                <th>Status</th>
            </tr>

            <c:forEach var="a" items="${ambulances}">

                <tr>
                    <td><c:out value="${a.name}"/></td>
                    <td><c:out value="${a.phone}"/></td>
                    <td><c:out value="${a.city}"/></td>
                    <td><c:out value="${a.district}"/></td>
                    <td><c:out value="${a.state}"/></td>

                    <td>
                        <c:choose>
                            <c:when test="${a.available}">
                                Available
                            </c:when>
                            <c:otherwise>
                                Unavailable
                            </c:otherwise>
                        </c:choose>
                    </td>
                </tr>

            </c:forEach>

        </table>

        <c:if test="${empty ambulances}">
            <p>No ambulance services found.</p>
        </c:if>

    </div>

    <a href="/" class="back-link">Back to Home</a>

</div>

</body>
</html>