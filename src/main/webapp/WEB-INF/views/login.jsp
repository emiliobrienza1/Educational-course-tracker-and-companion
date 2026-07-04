    <style>
    .form-control {
        font-size: 1.2rem; /* Increase font size */
        padding: 0.75rem;   /* Increase padding */
    }
</style>

<%@ taglib prefix="c" uri="jakarta.tags.core"  %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>IBM SkillsBuild Companion - Login</title>
    <link rel="stylesheet" href="<c:url value='/css/styles.css'/>">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet"> <!--bootstrap css-->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css">  <!--bootstrap icons-->
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container">
        <a class="navbar-brand" href="/">IBM Companion</a> <!-- Linked to dashboard.jsp -->
    </div>
</nav>

<c:if test="${not empty error_login}">
    <div class="alert alert-danger">${error_login}</div>
</c:if>
<c:if test="${not empty success_login}">
    <div class="alert alert-success">${success_login}</div>
</c:if>

<div class="d-flex justify-content-center align-items-center" style="height: 80vh;">
    <div class="col-md-4">
        <h2 class="text-center mb-4">Login</h2>

        <form action="/login" method="post">
            <div class="mb-3">
                <label class="form-label">Email</label>
                <input type="email" class="form-control" name="email" required>
            </div>
            <div class="mb-3">
                <label class="form-label">Password</label>
                <input type="password" class="form-control" name="password" required>
            </div>
            <div class="text-center mt-3">
                <button type="submit" class="btn btn-primary">Login</button>
            </div>
        </form>

        <div class="text-center mt-3">
            <p>Don't have an account? <a href="/register" class="text-decoration-none">Register</a></p>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
