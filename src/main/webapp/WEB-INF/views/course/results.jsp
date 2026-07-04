<%@ taglib prefix="c" uri="jakarta.tags.core"  %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>IBM SkillsBuild Companion</title>
    <link rel="stylesheet" href="<c:url value='/css/styles.css'/>">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet"> <!--bootstrap css-->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css">  <!--bootstrap icons-->
    <script src="<c:url value='/js/Achievements.js'/>"></script>
</head>
<body>
<!-- Navigation bar with dark background -->
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container">
        <a class="navbar-brand" href="/">IBM Companion</a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav" aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>
        <!-- Navbar items and links -->
        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav me-auto">
                <li class="active nav-item">
                    <a class="nav-link" href="/">Home</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="/enrolled">Enrolled</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="#">Completed</a>
                </li>
                <li class ="nav-item">
                    <a class="nav-link" href="/leaderboard">Leaderboard</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="/achievements">Achievements</a>
                </li>
            </ul>
            <!-- Search bar added here -->
            <form:form action="/courses" class="d-flex me-3" method="get">
                <input class="form-control me-2" type="search" placeholder="Search" value="${search}" name="search" aria-label="Search">
                <button class="btn btn-outline-light" type="submit">
                    <i class="bi bi-search"></i>
                </button>
                <%--                filter by difficulty--%>
                <div class="dropdown ms-2">
                    <button class="btn btn-outline-light dropdown-toggle" type="button" id="filterDropdown" data-bs-toggle="dropdown" aria-expanded="false">
                        <i class="bi bi-funnel"></i> <!-- Bootstrap Filter Icon -->
                    </button>
                    <ul class="dropdown-menu dropdown-menu-end" aria-labelledby="filterDropdown">
                        <li><a class="dropdown-item filter-option" href="#" data-value="">All Difficulties</a></li>
                        <li><a class="dropdown-item filter-option" href="#" data-value="5">5</a></li>
                        <li><a class="dropdown-item filter-option" href="#" data-value="4">4</a></li>
                        <li><a class="dropdown-item filter-option" href="#" data-value="3">3</a></li>
                        <li><a class="dropdown-item filter-option" href="#" data-value="2">2</a></li>
                        <li><a class="dropdown-item filter-option" href="#" data-value="1">1</a></li>
                    </ul>
                    <input type="hidden" name="difficulty" id="difficultyInput">
                </div>
                <!-- Profile and Login links -->
            </form:form>
            <ul class="navbar-nav">
                <li class="nav-item">
                    <a class="nav-link" href="#">Profile</a>
                </li>
            </ul>
            <ul class="navbar-nav">
                <li class="nav-item">
                    <a class="nav-link" href="/login">Login</a>
                </li>
            </ul>
        </div>
    </div>
</nav>

<div class="d-flex justify-content-center" style="margin-top: 15px">

    <h2>Search Results:</h2>
</div>
<div class="container mt-4">
    <c:if test="${empty items}">
        <!-- Show this div if no items are available -->
        <div class="col-12">
            <div class="alert alert-warning" role="alert">
                Your search yielded no results, more courses will be added in the future
            </div>
        </div>
    </c:if>
</div>
<!-- Display courses in a grid layout -->
<div class="container mt-4">
    <div class="row">
        <c:forEach var="item" items="${items}">
            <div class="col-md-4 mb-4">
                <div class="card">
                    <img src="<c:url value='/images/IBMimgs/${item.imgUrl}'/>" class="card-img-top" alt="Image">
                    <div class="card-body">
                        <h5 class="card-title">${item.name}</h5>
                        <p class="card-text">${item.description}</p>
                        <div class="d-flex justify-content-center">
                            <a href="${item.link}" class="btn btn-primary">Start</a>
                        </div>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
<!-- JavaScript to handle filter selection -->
<script>
    document.querySelectorAll('.filter-option').forEach(item => {
        item.addEventListener('click', function(event) {
            event.preventDefault();
            document.getElementById('difficultyInput').value = this.getAttribute('data-value');
            document.querySelector('form').submit(); // Auto-submit form when selecting a filter
        });
    });
</script>
</body>
</html>