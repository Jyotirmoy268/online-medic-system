<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Blood Services</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<header>
    <h1>Online Medic System</h1>
</header>

<div class="search-container">

    <h1>Emergency Blood Services</h1>

    <form action="/blood-banks" method="get" class="search-form">

        <div class="search-fields">

            <div class="form-group">
                <label>Blood Group</label>

                <select name="bloodGroup">

                    <option value="">All Blood Groups</option>

                    <c:forEach var="group"
                               items="A+,A-,B+,B-,AB+,AB-,O+,O-">

                        <option value="${group}"
                            ${bloodGroup eq group ? 'selected' : ''}>
                            ${group}
                        </option>

                    </c:forEach>

                </select>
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

        <a href="/blood-banks" class="btn reset-btn">
            Reset
        </a>

    </form>

    <p class="form-subtitle">
        Demo stock information. Contact the blood bank
        to confirm availability.
    </p>

    <div class="table-wrapper">

        <table border="1" cellpadding="10">

            <tr>
                <th>Blood Bank</th>
                <th>Blood Group</th>
                <th>Phone</th>
                <th>City</th>
                <th>District</th>
                <th>State</th>
                <th>Status</th>
            </tr>

            <c:forEach var="b" items="${bloodBanks}">

                <tr>
                    <td><c:out value="${b.name}"/></td>
                    <td><c:out value="${b.bloodGroup}"/></td>
                    <%-- <td>${b.units}</td> --%>
                    <td><c:out value="${b.phone}"/></td>
                    <td><c:out value="${b.city}"/></td>
                    <td><c:out value="${b.district}"/></td>
                    <td><c:out value="${b.state}"/></td>

                    <td>
                        <c:choose>
                            <c:when test="${b.units gt 0}">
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

        <c:if test="${empty bloodBanks}">
            <p>No blood bank records found.</p>
        </c:if>

    </div>

    <a href="/" class="back-link">Back to Home</a>

</div>

</body>
</html>