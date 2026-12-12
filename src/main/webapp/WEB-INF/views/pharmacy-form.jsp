<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Pharmacy Form</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<header>
    <h1>Online Medic System</h1>
</header>

<div class="registration-container">

    <div class="registration-card doctor-card">

        <h1>
            ${empty pharmacy.pharmacyId
                ? 'Add Pharmacy' : 'Edit Pharmacy'}
        </h1>

        <form action="/admin/pharmacies/save" method="post">

            <input type="hidden" name="csrfToken"
                   value="${sessionScope.csrfToken}">

            <input type="hidden" name="pharmacyId"
                   value="${pharmacy.pharmacyId}">

            <div class="form-grid">

                <div class="form-group">
                    <label>Pharmacy Name</label>
                    <input type="text" name="name"
                           value="<c:out value='${pharmacy.name}'/>"
                           required>
                </div>

                <div class="form-group">
                    <label>Medicine Name</label>
                    <input type="text" name="medicineName"
                           value="<c:out value='${pharmacy.medicineName}'/>"
                           required>
                </div>

                <div class="form-group">
                    <label>Price (₹)</label>
                    <input type="number" name="price"
                           value="${pharmacy.price}"
                           min="0" step="0.01" required>
                </div>

                <div class="form-group">
                    <label>Available Stock</label>
                    <input type="number" name="stock"
                           value="${pharmacy.stock}"
                           min="0" required>
                </div>

                <div class="form-group">
                    <label>Phone</label>
                    <input type="tel" name="phone"
                           value="<c:out value='${pharmacy.phone}'/>"
                           required>
                </div>

                <div class="form-group">
                    <label>City</label>
                    <input type="text" name="city"
                           value="<c:out value='${pharmacy.city}'/>"
                           required>
                </div>

                <div class="form-group">
                    <label>District</label>
                    <input type="text" name="district"
                           value="<c:out value='${pharmacy.district}'/>"
                           required>
                </div>

                <div class="form-group">
                    <label>State</label>
                    <input type="text" name="state"
                           value="<c:out value='${pharmacy.state}'/>"
                           required>
                </div>

            </div>

            <button type="submit" class="btn register-btn">
                Save Pharmacy
            </button>

        </form>

        <a href="/admin/pharmacies" class="back-link">
            Back to Pharmacies
        </a>

    </div>

</div>

</body>
</html>