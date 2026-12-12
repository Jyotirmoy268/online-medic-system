
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Registered Doctors</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<div class="table-wrapper">

    <h1>Registered Doctors</h1>

    <p class="success-message">
        <c:out value="${successMessage}"/>
    </p>

    <p class="error-message">
        <c:out value="${errorMessage}"/>
    </p>

    <table border="1" cellpadding="10">

        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Specialization</th>
            <th>Phone</th>
            <th>Qualification</th>
            <th>Experience</th>
            <th>City</th>
            <th>District</th>
            <th>State</th>
            <th>View</th>
            <th>Update Record</th>
            <th>Delete Record</th>
        </tr>

        <c:forEach var="doctor" items="${doctors}">

            <tr>
                <td>${doctor.doctorId}</td>
                <td><c:out value="${doctor.name}"/></td>
                <td><c:out value="${doctor.email}"/></td>
                <td><c:out value="${doctor.specialization}"/></td>
                <td><c:out value="${doctor.phone}"/></td>
                <td><c:out value="${doctor.qualification}"/></td>
                <td><c:out value="${doctor.experience}"/></td>
                <td><c:out value="${doctor.city}"/></td>
                <td><c:out value="${doctor.district}"/></td>
                <td><c:out value="${doctor.state}"/></td>
                <td>
                    <a href="/doctors/view/${doctor.doctorId}">
                        View
                    </a>
                </td>
                <td>
                    <a href="/doctors/edit/${doctor.doctorId}">
                        Edit
                    </a>
                </td>
                <td>
                    <form action="/doctors/delete/${doctor.doctorId}"
                          method="post" style="display:inline;">

                          <input type="hidden" name="csrfToken"
                                  value="${sessionScope.csrfToken}">

                        <button type="submit"
                                onclick="return confirm('Are you sure you want to delete this doctor?')">
                            Delete
                        </button>

                    </form>
                </td>
            </tr>

        </c:forEach>

    </table>

    <br>
    <a href="/admin/dashboard" class="btn">
        Back to Dashboard
    </a> &nbsp;

    <a href="/" class="btn">
            Back to Home
        </a>


</div>

</body>
</html>
