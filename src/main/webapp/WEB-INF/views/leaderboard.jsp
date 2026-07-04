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
    <title>IBM SkillsBuild Companion - Register</title>
    <link rel="stylesheet" href="<c:url value='/css/styles.css'/>">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet"> <!--bootstrap css-->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css">  <!--bootstrap icons-->
</head>
<body>
<!-- Navigation Bar with dark background -->
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container">
        <a class="navbar-brand" href="/">IBM Companion</a> <!-- Linked to dashboard.jsp -->
    </div>
</nav>
<!-- Table to display leaderboard -->
<div class="container mt-5">
    <h2 class="text-center">Leaderboard</h2>
    <table class="table table-striped table-bordered mt-4">
        <thead class="table-dark">
        <tr>
            <th>#</th>
            <th>Username</th>
            <th>Score</th>
        </tr>
        </thead>
        <!-- Table body with dynamic user data -->
        <tbody>
        <c:forEach var="user" items="${users}" varStatus="status">
            <tr>
                <td>${status.index + 1}</td>
                <td>${user.username}</td>
                <td>${user.score}</td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>