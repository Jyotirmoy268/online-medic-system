
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Registered Patients</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<div  class="table-wrapper">
    <h1>Registered Patients</h1>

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
            <th>Phone</th>
            <th>Update Record</th>
            <th>Delect Record</th>
            <th>View</th>
        </tr>

        <c:forEach var="patient" items="${patients}">
            <tr>
                <td>${patient.patientId}</td>
                <td>${patient.name}</td>
                <td>${patient.email}</td>
                <td>${patient.phone}</td>
                <td>
                    <a href="/patients/edit/${patient.patientId}">Edit</a>

                </td>
                <td>
                 <form action="/patients/delete/${patient.patientId}"
                       method="post"
                       style="display:inline;">

                    <input type="hidden" name="csrfToken"
                    value="${sessionScope.csrfToken}">

                    <button type="submit"
                             onclick="return confirm('Are you sure you want to delete this patient?')">
                         Delete
                    </button>
                 </form>
                </td>
                <td>
                    <a href="/patients/view/${patient.patientId}">View</a>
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
