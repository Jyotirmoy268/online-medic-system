
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Find Doctors</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<div class="search-container">

    <h1>Find Doctors</h1>

    <p class="form-subtitle">
        Search doctors by name, specialization and location
    </p>

    <form action="/doctors/search" method="get"
          class="search-form">

        <div class="search-fields">

        <div class="form-group">
            <label>Doctor Name:</label>

            <input type="text" name="name"
                   placeholder="Enter doctor name"
                   value="<c:out value='${name}'/>">
        </div>

        <div class="form-group">
            <label>Specialization:</label>

            <input type="text" name="specialization"
                   placeholder="Enter specialization"
                   value="<c:out value='${specialization}'/>">
        </div>

            <div class="form-group">
                <label>City:</label>
                <input type="text" name="city" placeholder="Enter city" value="<c:out value='${city}'/>">
            </div>

            <div class="form-group">
                <label>District:</label>
                <input type="text" name="district"
                       placeholder="Enter district"
                       value="<c:out value='${district}'/>">
            </div>

            <div class="form-group">
                <label>State:</label>
                <input type="text" name="state"
                       placeholder="Enter state"
                       value="<c:out value='${state}'/>">
            </div>

        </div>

        <button type="submit" class="btn">
            Search Doctors
        </button>

        <a href="/doctors/search" class="btn reset-btn">
            Reset
        </a>

    </form>

    <div class="doctor-results">

        <c:if test="${empty doctors}">
            <p>No doctors found matching your search criteria.</p>
        </c:if>

        <c:forEach var="doctor" items="${doctors}">

            <div class="doctor-result-card">

                <c:if test="${not empty doctor.photo}">

                    <img src="/doctor/photo/${doctor.doctorId}"
                         class="profile-photo"
                         alt="Doctor Photo">

                </c:if>

                <h2><c:out value="${doctor.name}"/></h2>

                <p class="doctor-specialization">
                    <c:out value="${doctor.specialization}"/>
                </p>

                <p>
                    <strong>Qualification:</strong>
                    <c:out value="${doctor.qualification}"/>
                </p>

                <p>
                    <strong>Experience:</strong>
                    <c:out value="${doctor.experience}"/>
                </p>

                <p>
                    <strong>Location:</strong>
                    <c:out value="${doctor.city}"/>,
                    <c:out value="${doctor.district}"/>,
                    <c:out value="${doctor.state}"/>
                </p>

                <a href="/doctors/view/${doctor.doctorId}"
                   class="btn">
                    View Details
                </a>

            </div>

        </c:forEach>

    </div>

    <a href="/patient/dashboard" class="back-link">
        Back to Patient Dashboard
    </a>

</div>

</body>
</html>

