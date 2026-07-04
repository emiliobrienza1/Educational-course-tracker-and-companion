<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>User Profile</title>
    <link rel="stylesheet" href="<c:url value='/css/styles.css'/>">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .top-left-btn {
            position: absolute;
            top: 20px;
            left: 20px;
        }

    </style>
</head>
<body>

<!-- Navbar with black background -->
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container">
        <a class="navbar-brand" href="/">IBM Companion</a> <!-- Linked to dashboard.jsp -->
    </div>
</nav>
<!-- Main container for profile content -->
<div class="container mt-5">
    <h2 class="text-center">User Profile</h2>
    <!-- Display success message if available -->
    <c:if test="${not empty message}">
        <div class="alert alert-success">${message}</div>
    </c:if>

    <form action="/profile/update" method="post">
        <div class="mb-3">
            <label class="form-label">Email:</label>
            <input type="email" class="form-control" name="email" value="${user.email}" required>
        </div>
        <div class="mb-3">
            <label class="form-label">Username:</label>
            <input type="text" class="form-control" name="username" value="${user.username}" required>
        </div>
        <button type="submit" class="btn btn-primary">Update Profile</button>
    </form>

    <hr>
    <!-- Section to change user password -->
    <h3>Change Password</h3>
    <form action="/profile/change-password" method="post">
        <div class="mb-3">
            <label class="form-label">Old Password:</label>
            <input type="password" class="form-control" name="oldPassword" required>
        </div>
        <div class="mb-3">
            <label class="form-label">New Password:</label>
            <input type="password" class="form-control" name="newPassword" required>
        </div>
        <button type="submit" class="btn btn-warning">Change Password</button>
    </form>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
