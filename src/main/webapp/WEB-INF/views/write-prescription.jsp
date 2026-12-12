<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Write Prescription</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<header>
    <h1>Online Medic System</h1>
</header>

<div class="registration-container">

    <div class="registration-card doctor-card">

        <h1>Write Prescription</h1>

        <p>
            <strong>Patient:</strong>
            <c:out value="${appointment.patient.name}"/>
        </p>

        <p>
            <strong>Appointment ID:</strong>
            ${appointment.appointmentId}
        </p>

        <form action="/doctor/prescription/save" method="post">

            <input type="hidden" name="csrfToken"
                   value="${sessionScope.csrfToken}">

            <input type="hidden" name="appointmentId"
                   value="${appointment.appointmentId}">

            <div class="form-group">
                <label>Diagnosis</label>
                <textarea name="diagnosis" rows="3" required><c:out value="${prescription.diagnosis}"/></textarea>
            </div>

            <div class="form-group">
                <label>Medicines, Dosage and Duration</label>
                <textarea name="medicines" rows="5" required><c:out value="${prescription.medicines}"/></textarea>
            </div>

            <div class="form-group">
                <label>Advice</label>
                <textarea name="advice" rows="4"><c:out value="${prescription.advice}"/></textarea>
            </div>

            <button type="submit" class="btn register-btn">
                Save Prescription
            </button>

        </form>

        <a href="/doctor/appointments" class="back-link">
            Back to Appointments
        </a>

    </div>

</div>

</body>
</html>